package com.example.springboot.service.impl;

import com.example.springboot.entity.Economic;
import com.example.springboot.mapper.EconomicMapper;
import com.example.springboot.service.IEconomicService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author swb
 * @since 2023-10-06
 */
@Service
public class EconomicServiceImpl extends ServiceImpl<EconomicMapper, Economic> implements IEconomicService {

    @Autowired
    EconomicMapper economicMapper;
    @Autowired
    EconomicServiceImpl economicServicer;


    public Map<String, Object> getSeconTotalInfo() {
        // 获取三组数据
        List<Map<String, Object>> productData = getProductInfo();
        List<List<Map<String, Object>>> tradeData = getTradeInfo();
        List<List<Map<String, Object>>> investmentData = getInvestmentInfo();

        List<Map<String, Object>> totalData = new ArrayList<>();
        Map<String, Integer> index = new HashMap<>();

        HashMap<String,String> a = new HashMap<String,String>();
        a.put("a","a");

        // 遍历产品数据
        for (Map<String, Object> product : productData) {
            Map<String, Object> item = new HashMap<>();
            item.put("country", product.get("country"));
            item.put("product_Info", createInfoStructure(product.get("info")));
            index.put((String) product.get("country"), totalData.size());

            totalData.add(item);
        }

        // 遍历投资数据
        for (List<Map<String, Object>> investment : investmentData) {
            for (Map<String, Object> data : investment) {
                int idx = index.get(data.get("country"));
                totalData.get(idx).put("investment_Info", createInfoStructure(data.get("info")));
            }
        }

        // 遍历贸易数据
        for (List<Map<String, Object>> trade : tradeData) {
            for (Map<String, Object> data : trade) {
                int idx = index.get(data.get("country"));
                totalData.get(idx).put("trade_Info", createInfoStructure(data.get("info")));
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("totalData", totalData);

        return result;
    }

    private Map<String, Object> createInfoStructure(Object info) {
        Map<String, Object> structure = new HashMap<>();
        structure.put("info", info);
        structure.put("year", Arrays.asList("2012", "2013", "2014", "2015", "2016", "2017", "2018", "2019"));
        return structure;
    }




//国外生产总值
    public List<Map<String, Object>> getProductInfo() {

        List<Map<String, Object>> data = economicMapper.getMproductInfo();
        List<Map<String, Object>> yearData = economicMapper.getMUeconomic();
        List<String> yearItem = new ArrayList<>();

        for (int i = 0; i < yearData.size(); i++) {
            yearItem.add(yearData.get(i).get("Year").toString());
        }

        List<Map<String, Object>> productData = new ArrayList<>();

        for (Map<String, Object> value : data) {
            int flag = 0;
            int index = 0;
            Map<String, Object> productItem = new HashMap<>();

            if (yearItem.get(yearItem.size() - 1).equals("2020")) {
                productItem.put("name", null);
                productItem.put("2012", null);
                productItem.put("2013", null);
                productItem.put("2014", null);
                productItem.put("2015", null);
                productItem.put("2016", null);
                productItem.put("2017", null);
                productItem.put("2018", null);
                productItem.put("2019", null);
                productItem.put("2020", null);
            } else {
                productItem.put("name", null);
                productItem.put("2012", null);
                productItem.put("2013", null);
                productItem.put("2014", null);
                productItem.put("2015", null);
                productItem.put("2016", null);
                productItem.put("2017", null);
                productItem.put("2018", null);
                productItem.put("2019", null);
            }

            for (int i = 0; i < productData.size(); i++) {
                Map<String, Object> inValue = productData.get(i);
                if (inValue != null && value.get("Country_Name").equals(inValue.get("name"))) {
                    flag = 1;
                    index = i;
                }
            }

            if (flag == 1) {
                productData.get(index).put(value.get("Year").toString(), value.get("Total_output_value"));
            } else {
                productItem.put("name", value.get("Country_Name"));
                productItem.put(value.get("Year").toString(), value.get("Total_output_value"));
                productData.add(productItem);
            }
        }

        return productData;
    }

//    进出口数据
    public List<List<Map<String, Object>>> getTradeInfo() {
        List<Map<String, Object>> data = economicMapper.getMtradeInfo();
        List<Map<String, Object>> yearData = economicMapper.getMUeconomic();
        List<String> yearItem = new ArrayList<>();
        for (int i = 0; i < yearData.size(); i++) {
            yearItem.add((String) yearData.get(i).get("Year"));
        }

        // 存放所有的进出口总额的数据
        List<Map<String, Object>> ioData = new ArrayList<>();
        // 存放所有的出口数据
        List<Map<String, Object>> oData = new ArrayList<>();
        // 存放所有的进口数据
        List<Map<String, Object>> iData = new ArrayList<>();

        for (Map<String, Object> value : data) {
            int flag = 0;
            int index = 0;

            Map<String, Object> ioItem = new HashMap<>();
            Map<String, Object> oItem = new HashMap<>();
            Map<String, Object> iItem = new HashMap<>();

            if (yearItem.get(yearItem.size() - 1).equals("2020")) {
                ioItem.put("name", null);
                ioItem.put("2012", null);
                ioItem.put("2013", null);
                ioItem.put("2014", null);
                ioItem.put("2015", null);
                ioItem.put("2016", null);
                ioItem.put("2017", null);
                ioItem.put("2018", null);
                ioItem.put("2019", null);
                ioItem.put("2020", null);

                oItem.put("name", null);
                oItem.put("2012", null);
                oItem.put("2013", null);
                oItem.put("2014", null);
                oItem.put("2015", null);
                oItem.put("2016", null);
                oItem.put("2017", null);
                oItem.put("2018", null);
                oItem.put("2019", null);
                oItem.put("2020", null);

                iItem.put("name", null);
                iItem.put("2012", null);
                iItem.put("2013", null);
                iItem.put("2014", null);
                iItem.put("2015", null);
                iItem.put("2016", null);
                iItem.put("2017", null);
                iItem.put("2018", null);
                iItem.put("2019", null);
                iItem.put("2020", null);
            } else {
                ioItem.put("name", null);
                ioItem.put("2012", null);
                ioItem.put("2013", null);
                ioItem.put("2014", null);
                ioItem.put("2015", null);
                ioItem.put("2016", null);
                ioItem.put("2017", null);
                ioItem.put("2018", null);
                ioItem.put("2019", null);

                oItem.put("name", null);
                oItem.put("2012", null);
                oItem.put("2013", null);
                oItem.put("2014", null);
                oItem.put("2015", null);
                oItem.put("2016", null);
                oItem.put("2017", null);
                oItem.put("2018", null);
                oItem.put("2019", null);

                iItem.put("name", null);
                iItem.put("2012", null);
                iItem.put("2013", null);
                iItem.put("2014", null);
                iItem.put("2015", null);
                iItem.put("2016", null);
                iItem.put("2017", null);
                iItem.put("2018", null);
                iItem.put("2019", null);
            }

            for (int key = 0; key < ioData.size(); key++) {
                Map<String, Object> inValue = ioData.get(key);
                if (inValue != null && value.get("Country_Name").equals(inValue.get("name"))) {
                    flag = 1;
                    index = key;
                }
            }

            if (flag == 1) {
                ioData.get(index).put((String) value.get("Year"), value.get("Total_import_and_export"));
                oData.get(index).put((String) value.get("Year"), value.get("Export"));
                iData.get(index).put((String) value.get("Year"), value.get("Import"));
            } else {
                ioItem.put("name", value.get("Country_Name"));
                ioItem.put((String) value.get("Year"), value.get("Total_import_and_export"));
                oItem.put("name", value.get("Country_Name"));
                oItem.put((String) value.get("Year"), value.get("Export"));
                iItem.put("name", value.get("Country_Name"));
                iItem.put((String) value.get("Year"), value.get("Import"));
                ioData.add(ioItem);
                oData.add(oItem);
                iData.add(iItem);
            }
        }

        List<List<Map<String, Object>>> tradeData = new ArrayList<>();
        tradeData.add(ioData);
        tradeData.add(oData);
        tradeData.add(iData);

        return tradeData;
    }
//    对外投资数据
    public List<List<Map<String, Object>>> getInvestmentInfo() {

        List<Map<String, Object>> data = economicMapper.getMinvestmentInfo();
        List<Map<String, Object>> yearData = economicMapper.getMUeconomic();
        List<String> yearItem = new ArrayList<>();
        for (int i = 0; i < yearData.size(); i++) {
            yearItem.add((String) yearData.get(i).get("Year"));
        }

        // 存放所有的对外投资数据
        List<Map<String, Object>> investData = new ArrayList<>();
        // 存放所有的使用外资数据
        List<Map<String, Object>> useData = new ArrayList<>();

        for (Map<String, Object> value : data) {
            int flag = 0;
            int index = 0;

            Map<String, Object> investItem = new HashMap<>();
            Map<String, Object> useItem = new HashMap<>();

            if (yearItem.get(yearItem.size() - 1).equals("2020")) {
                investItem.put("name", null);
                investItem.put("2012", null);
                investItem.put("2013", null);
                investItem.put("2014", null);
                investItem.put("2015", null);
                investItem.put("2016", null);
                investItem.put("2017", null);
                investItem.put("2018", null);
                investItem.put("2019", null);
                investItem.put("2020", null);

                useItem.put("name", null);
                useItem.put("2012", null);
                useItem.put("2013", null);
                useItem.put("2014", null);
                useItem.put("2015", null);
                useItem.put("2016", null);
                useItem.put("2017", null);
                useItem.put("2018", null);
                useItem.put("2019", null);
                useItem.put("2020", null);
            } else {
                investItem.put("name", null);
                investItem.put("2012", null);
                investItem.put("2013", null);
                investItem.put("2014", null);
                investItem.put("2015", null);
                investItem.put("2016", null);
                investItem.put("2017", null);
                investItem.put("2018", null);
                investItem.put("2019", null);

                useItem.put("name", null);
                useItem.put("2012", null);
                useItem.put("2013", null);
                useItem.put("2014", null);
                useItem.put("2015", null);
                useItem.put("2016", null);
                useItem.put("2017", null);
                useItem.put("2018", null);
                useItem.put("2019", null);
            }

            for (int key = 0; key < investData.size(); key++) {
                Map<String, Object> inValue = investData.get(key);
                if (inValue != null && value.get("Country_Name").equals(inValue.get("name"))) {
                    flag = 1;
                    index = key;
                }
            }

            if (flag == 1) {
                investData.get(index).put((String) value.get("Year"), value.get("Invest_foreign_money"));
                useData.get(index).put((String) value.get("Year"), value.get("Use_foreign_money"));
            } else {
                investItem.put("name", value.get("Country_Name"));
                investItem.put((String) value.get("Year"), value.get("Invest_foreign_money"));
                useItem.put("name", value.get("Country_Name"));
                useItem.put((String) value.get("Year"), value.get("Use_foreign_money"));
                investData.add(investItem);
                useData.add(useItem);
            }
        }

        List<List<Map<String, Object>>> investmentData = new ArrayList<>();
        investmentData.add(investData);
        investmentData.add(useData);

        return investmentData;
    }
}
