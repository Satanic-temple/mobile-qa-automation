package utils;

import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Sorts;
import org.bson.conversions.Bson;

import java.util.*;
import java.util.regex.Pattern;

import static com.mongodb.client.model.Filters.regex;
import static javax.management.Query.and;
import static org.mozilla.javascript.ScriptRuntime.eq;

public class QueryRepository {

    private List<QueryDefinitions> queries= new ArrayList<>();
    private  static QueryRepository instance= new QueryRepository();

    private QueryRepository()
    {
        queries.add(new QueryDefinitions(
                "cold",
                "store_products",
                Filters.and(
                        Filters.eq("handling", "Cold"),
                        Filters.eq("is_active", true),
                        Filters.eq("age_restricted", false),
                        Filters.eq("available", true),
                        Filters.ne("price",0),
                        Filters.eq("subcategory","Slurpee"),
                        Filters.not(regex("name", "test", "i"))),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "Hot",
                "store_products",
                Filters.and(
                        Filters.eq("handling", "Hot"),
                        Filters.eq("is_active", true),
                        Filters.eq("age_restricted", false),
                        Filters.eq("available", true),
                        Filters.ne("price",0),
                        Filters.eq("subcategory","Coffee"),
                        Filters.not(regex("name", "test", "i"))),
                Projections.include("name", "availableQuantity","product_id","upc","price"),
                Sorts.descending("availableQuantity")
        ));
        queries.add(new QueryDefinitions(
                "Modifiers_Soda",
                "store_products",
                Filters.and(
                        Filters.eq("category", "Drinks"),
                        Filters.eq("subcategory", "Soda"),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.eq("age_restricted", false),
                        Filters.nin("flavor_name", null, ""),
                        Filters.nin("size_value", null, ""),
                        Filters.nin("name", null, ""),
                        Filters.nin("type", null, "")
                ),
                Projections.include("name", "availableQuantity", "product_id", "upc", "price"),
                Sorts.descending("availableQuantity")
        ));
        queries.add(new QueryDefinitions(
                "Modifiers_Coffee",
                "store_products",
                Filters.and(
                        Filters.eq("category", "Drinks"),
                        Filters.eq("subcategory", "Coffee"),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.eq("age_restricted", false),
                        Filters.nin("flavor_name", null, ""),
                        Filters.nin("size_value", null, ""),
                        Filters.nin("name", null, ""),
                        Filters.nin("type", null, "")
                ),
                Projections.include("name", "availableQuantity", "product_id", "upc", "price"),
                Sorts.descending("availableQuantity")
        ));
        queries.add(new QueryDefinitions(
                "Modifiers_Slurpee",
                "store_products",
                Filters.and(
                        Filters.eq("category", "Drinks"),
                        Filters.eq("subcategory", "Slurpee"),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.eq("age_restricted", false),
                        Filters.nin("flavor_name", null, ""),
                        Filters.nin("size_value", null, ""),
                        Filters.nin("name", null, ""),
                        Filters.nin("type", null, "")
                ),
                Projections.include("name", "availableQuantity", "product_id", "upc", "price"),
                Sorts.descending("availableQuantity")
        ));
        queries.add(new QueryDefinitions(
                "IgnoreItemCarryStatus",
                "store_products",
                Filters.and(
                        Filters.exists("apply_carry_status", false),
                        Filters.eq("is_active", true),
                        Filters.eq("age_restricted", false),
                        Filters.eq("available", true)),
                Projections.include("name", "availableQuantity","product_id","upc","price"),
                Sorts.descending("availableQuantity")
        ));
        queries.add(new QueryDefinitions(
                "Multipliers",
                "store_products",
                Filters.and(
                        Filters.gt("multiplier", 1),
                        Filters.eq("is_active", true),
                        Filters.eq("age_restricted", false),
                        Filters.eq("available", true)),
                Projections.include("name", "availableQuantity","product_id","upc","price"),
                Sorts.descending("availableQuantity")
        ));
        queries.add(new QueryDefinitions(
                "promo_bogo_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "bogo"),
                        //Filters.in("limit", null, 2),
                        Filters.eq("limit", 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.eq("channel", "7now"),
                        Filters.eq("condition_slins.quantity", 2),
                        Filters.ne("items", "244778"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country","US")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_bogo_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "bogo"),
                        //Filters.in("limit", null, 2),
                        Filters.eq("limit", 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.eq("channel", "7now"),
                        Filters.eq("condition_slins.quantity", 2),
                        Filters.exists("vault_name", false),
                        Filters.eq("country","CA")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_itemDiscount$Off-EachItem_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "item_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("rewards.type", "fixed"),
                        Filters.exists("rewards.slin", true),
                        Filters.eq("rewards.quantity", 1),
                        Filters.eq("country","US"),
                        Filters.eq("dollar_off", true),
                        Filters.exists("vault_name", false),
                        Filters.eq("channel", "7now"),
                        Filters.size("custom_conditions", 1),
                        Filters.ne("marketing.desc", ""),
                        Filters.nin("marketing.desc",null, "")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_itemDiscount$Off-EachItem_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "item_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("rewards.type", "fixed"),
                        Filters.exists("rewards.slin", true),
                        Filters.gte("rewards.quantity", 1),
                        Filters.eq("country","CA"),
                        Filters.eq("dollar_off", true),
                        Filters.exists("vault_name", false),
                        Filters.eq("channel", "7now")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_itemDiscount$Off-AllItem_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "item_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("rewards.type", "fixed"),
                        Filters.exists("rewards.slin", true),
                        Filters.gte("rewards.quantity", 2),
                        Filters.eq("country","US"),
                        Filters.eq("dollar_off", true),
                        Filters.exists("vault_name", false),
                        Filters.eq("channel", "7now")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_buyItemSave$onSecond_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "buy_x_save_y"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("rewards.type", "fixed"),
                        Filters.exists("rewards.slin", true),
                        Filters.gte("rewards.quantity", 1),
                        Filters.eq("country","US"),
                        Filters.exists("vault_name", false),
                        Filters.eq("channel", "7now")
                ),

                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")

        ));
        queries.add(new QueryDefinitions(
                "promo_buyItemAndGetAtFixed$onSecond_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "buy_x_save_y"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.exists("rewards.slin", true),
                        Filters.gte("rewards.quantity", 1),
                        Filters.eq("country","US"),
                        Filters.exists("vault_name", false),
                        Filters.eq("channel", "7now")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("limit")
        ));
        queries.add(new QueryDefinitions(
                "promo_buyItemSave$onSecond_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "buy_x_save_y"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.exists("rewards.slin", true),
                        Filters.gte("rewards.quantity", 1),
                        Filters.eq("country","CA"),
                        Filters.exists("vault_name", false),
                        Filters.eq("channel", "7now")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_buyXgetY_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "buy_x_get_y"),
                        Filters.in("discount_type", "off"),
                        Filters.in("limit", null, 2),
                        Filters. exists("items", true),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.slin", true),
                        Filters.eq("channel", "7now"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country", "US"),
                        Filters.exists("store", false)
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                //Sorts.ascending("condition_slins.0.quantity")
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_buyXgetY_Limit",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "buy_x_get_y"),
                        Filters.in("discount_type", "off"),
                        Filters.eq("limit", 2),
                        Filters. exists("items", true),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.gte("rewards.quantity", 1),
                        Filters.exists("rewards.slin", true),
                        Filters.eq("channel", "7now"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country", "US"),
                        Filters.exists("store", false)
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_buyXgetY_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "buy_x_get_y"),
                        Filters.in("discount_type", "off"),
                       // Filters.in("limit", null, 2),
                        Filters. exists("items", true),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.gte("rewards.quantity", 1),
                        Filters.exists("rewards.slin", true),
                        Filters.eq("country","CA"),
                        Filters.exists("vault_name", false),
                        Filters.eq("channel", "7now"),
                        Filters.exists("store", false)
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketLevel%offXProducts_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "basket_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        //Filters.not(regex("name", "^7NOW_QSR_", "i")),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.ne("marketing.desc", ""),
                        Filters.exists("marketing.min_basket_value", false),
                        Filters.eq("rewards.type", "percent"),
                        //Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("channel", "7now"),
                        Filters.eq("country","US"),
                        Filters.exists("vault_name", false)
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketLevel%offXProducts_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "basket_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.not(regex("name", "^7NOW_QSR_", "i")),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("marketing.min_basket_value", false),
                        Filters.eq("rewards.type", "percent"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("channel", "7now"),
                        Filters.eq("country","CA"),
                        Filters.exists("vault_name", false),
                        Filters. eq("coupons", Arrays.asList())
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketLevel%offAmount_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "basket_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.not(regex("name", "^7NOW_QSR_", "i")),
                        Filters.ne("name", "7NOW_BASKET_DISCOUNT_$100_20%OFF"),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.ne("marketing.desc","Buy $12 Get 30% off"),
                        Filters.exists("marketing.min_basket_value", true),
                        Filters.eq("rewards.type", "percent"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("channel", "7now"),
                        Filters.eq("country","US"),
                        Filters.exists("vault_name", false),
                        Filters. eq("coupons", Arrays.asList())
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketDiscount$Off_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "basket_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.not(regex("name", "^7NOW_QSR_", "i")),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("marketing.min_basket_value", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("channel", "7now"),
                        Filters.eq("country","US"),
                        Filters.exists("vault_name", false),
                        Filters. eq("coupons", Arrays.asList()),
                        Filters.exists("state", false),
                        Filters.exists("store", false)
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketDiscount$Off_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "basket_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.not(regex("name", "^7NOW_QSR_", "i")),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("marketing.min_basket_value", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("channel", "7now"),
                        Filters.eq("country","CA"),
                        Filters.exists("vault_name", false),
                        Filters. eq("coupons", Arrays.asList())
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketDiscountDMA_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "basket_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.not(regex("name", "^7NOW_QSR_", "i")),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("channel", "7now"),
                        Filters.regex("custom_conditions.path", "dma"),
                        Filters.eq("country", "US"),
                        Filters.exists("vault_name", false),
                        Filters. eq("coupons", Arrays.asList())
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketDiscountDMA_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "basket_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.not(regex("name", "^7NOW_QSR_", "i")),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("channel", "7now"),
                        Filters.regex("custom_conditions.path", "dma"),
                        Filters.eq("country", "CA"),
                        Filters.exists("vault_name", false),
                        Filters. eq("coupons", Arrays.asList())
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketDiscountState_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", Arrays.asList("basket_discount")),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("operation", "created"),
                        Filters.and(
                                //Filters.regex("name", "7NOW_", "i"),
                                Filters.not(Filters.regex("name", "^7NOW_QSR_", "i"))
                        ),
                        Filters.in("limit", Arrays.asList(null, 2)),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.min_basket_value", false),
                        Filters.eq("coupons", Arrays.asList()),
                        Filters.eq("country", "US"),
                        Filters.exists("vault_name", false),
                        Filters.exists("state", true),
                        Filters.size("custom_conditions", 1)
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketDiscountNation_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", Arrays.asList("basket_discount")),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("operation", "created"),
                        Filters.and(
                                //Filters.regex("name", "7NOW_", "i"),
                                Filters.not(Filters.regex("name", "^7NOW_QSR_", "i"))
                        ),
                        Filters.in("limit", Arrays.asList(null, 2)),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.min_basket_value", false),
                        Filters.eq("coupons", Arrays.asList()),
                        Filters.eq("country", "US"),
                        Filters.exists("state", false),
                        Filters.exists("vault_name", false),
                        Filters.size("custom_conditions", 1)
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_bundles%Off_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", Arrays.asList("bundles")),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "percent"),
                        Filters.exists("rewards.quantity", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("country", "US"),
                        Filters.eq("operation", "created"),
                        Filters.in("limit", Arrays.asList(null, 2)),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("vault_name", false),
                        Filters.in("channel", Arrays.asList("7now")),
                        Filters.in("discount_type", Arrays.asList("off", "flat"))
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_bundles$Off_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", Arrays.asList("bundles")),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "fixed"),
                        Filters.exists("rewards.quantity", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("country", "US"),
                        Filters.eq("operation", "created"),
                        Filters.in("limit", Arrays.asList(null, 2)),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("vault_name", false),
                        Filters.in("channel", Arrays.asList("7now")),
                        Filters.in("discount_type", Arrays.asList("off", "flat"))
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_bundlesFixed_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", Arrays.asList("bundles")),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.exists("rewards.quantity", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("country", "US"),
                        Filters.eq("operation", "created"),
                        Filters.in("limit", Arrays.asList(null, 2)),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("vault_name", false),
                        Filters.in("channel", Arrays.asList("7now")),
                        Filters.in("discount_type", Arrays.asList("off", "flat"))
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_bundlesFixed_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", Arrays.asList("bundles")),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.exists("rewards.quantity", true),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("country", "CA"),
                        Filters.eq("operation", "created"),
                        Filters.in("limit", Arrays.asList(null, 2)),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("vault_name", false),
                        Filters.in("channel", Arrays.asList("7now")),
                        Filters.in("discount_type", Arrays.asList("off", "flat"))
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_basketDiscount$OffXProducts_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.eq("offerType", "basket_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("operation", "created"),
                        //regex("name", "7NOW_", "i"),
                        Filters.not(regex("name", "^7NOW_QSR_", "i")),
                        Filters.eq("published_status", "yes"),
                        Filters.lte("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("marketing.desc", true),
                        Filters.exists("marketing.min_basket_value", false),
                        Filters.eq("rewards.type", "full"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("rewards.amount", true),
                        Filters.eq("channel", "7now"),
                        Filters.eq("country","US"),
                        Filters.exists("vault_name", false),
                        Filters. eq("coupons", Arrays.asList()),
                        Filters.nin("items", null, "", "171292")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_itemDiscount%Off-EachItem_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "item_discount"),
                        Filters.eq("promoType", "item"),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "percent"),
                        Filters.gte("rewards.quantity", 1),
                        Filters.eq("operation", "created"),
                        Filters.in("limit", null, 2),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.in("channel", "7now"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country", "US")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_itemDiscountFixed$EachItem_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "item_discount"),
                        Filters.eq("promoType", "item"),
                        Filters.exists("marketing.desc", true),
                        Filters.eq("rewards.type", "full"),
                        Filters.gte("rewards.quantity", 1),
                        Filters.eq("operation", "created"),
                        Filters.in("limit", null, 2),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.in("channel", "7now"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country", "US")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_FreeDeliveryPurchaseProducts_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "free_delivery"),
                        Filters.in("limit", null, 2),
                        Filters.eq("rewards.type", "full"),
                        Filters.exists("rewards.slin", true),
                        Filters.exists("marketing.promo_category", true),
                        Filters.eq("operation", "created"),
                        Filters.eq("published_status", "yes"),
                        Filters.exists("items", true),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.in("channel", "7now"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country", "US"),
                        Filters.size("custom_conditions", 2),
                        Filters.eq("marketing.store_id","38463")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_itemDiscountFixed$OffEachItem_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "item_discount"),
                        Filters.eq("promoType", "item"),
                        Filters.eq("marketing.discount_for_automation", "FixedEach"),
                        Filters.exists("marketing.desc", true),
                        Filters.ne("marketing.desc", ""),
                        Filters.in("limit", null, 2),
                        Filters.eq("rewards.type", "full"),
                        Filters.gt("rewards.quantity",1),
                        Filters.exists("marketing.promo_price", true),
                        Filters.exists("rewards.slin", true),
                        Filters.eq("operation", "created"),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.in("channel", "7now"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country", "US")

                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_itemDiscountFixed$OffEachItem_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "item_discount"),
                        Filters.eq("promoType", "item"),
                       // Filters.ne("marketing.discount_for_automation", "FixedAll"),
                        Filters.exists("marketing.desc", true),
                        Filters.ne("marketing.desc", ""),
                        Filters.eq("rewards.type", "fixed"),
                        Filters.eq("rewards.quantity", 1),
                        Filters.exists("marketing.promo_price", true),
                        Filters.exists("rewards.slin", true),
                        Filters.eq("operation", "created"),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.in("channel", "7now"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country", "CA")

                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_itemDiscountFixed$OffAllItem_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "item_discount"),
                        Filters.eq("promoType", "item"),
                        Filters.eq("marketing.discount_for_automation", "FixedAll"),
                        Filters.exists("marketing.desc", true),
                        Filters.ne("marketing.desc", ""),
                        Filters.in("limit", null, 2),
                        Filters.eq("rewards.type", "full"),
                        Filters.gte("rewards.quantity",1),
                        Filters.exists("marketing.promo_price", true),
                        Filters.exists("rewards.slin", true),
                        Filters.eq("operation", "created"),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.in("channel", "7now"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country", "US")

                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_itemDiscountFixed$OffAllItem_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "item_discount"),
                        Filters.eq("promoType", "item"),
                        Filters.eq("marketing.discount_for_automation", "FixedAll"),
                        Filters.exists("marketing.desc", true),
                        Filters.ne("marketing.desc", ""),
                       // Filters.in("limit", null, 2),
                        Filters.eq("rewards.type", "full"),
                        //Filters.gte("rewards.quantity",2),
                        Filters.exists("marketing.promo_price", true),
                        Filters.exists("rewards.slin", true),
                        Filters.eq("operation", "created"),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.in("channel", "7now"),
                        Filters.exists("vault_name", false),
                        Filters.eq("country", "CA")

                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_FreeItem-Xamount-GP User_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "item_discount"),
                        Filters.in("limit", null, 2),
                        Filters.eq("country", "US"),
                        Filters.eq("marketing.promo_type", "one_free_item"),
                        Filters.eq("operation", "created"),
                        Filters.eq("published_status", "yes"),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.in("channel", "7now"),
                        Filters.exists("reward_group", true),
                        Filters.elemMatch("custom_conditions",
                                Filters.and(
                                        Filters.eq("path", ".details.is_user_subscribed"),
                                        Filters.eq("value", true)
                                )
                        )),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_FreeDelivery$XAmount_US",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "free_delivery"),
                        Filters.exists("marketing.min_basket_value", true),
                        Filters.eq("country", "US"),
                        Filters.exists("marketing.promo_code", false),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("vault_name", false)),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "promo_FreeDelivery$XAmount_CA",
                "promo_engine_promos",
                Filters.and(
                        Filters.in("offerType", "free_delivery"),
                       // Filters.exists("marketing.min_basket_value", true),
                        Filters.eq("country", "CA"),
                        Filters.exists("marketing.promo_code", false),
                        Filters.exists("marketing.vaultName", false),
                        Filters.lt("startDateISO", new Date()),
                        Filters.gte("expirationDateISO", new Date()),
                        Filters.exists("vault_name", false)),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")
        ));
        queries.add(new QueryDefinitions(
                "storeProducts_$0-1_US",
                "store_products",
                Filters.and(
                       // Filters.eq("store_id", "39216"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.gt("limit_per_order",5),
                        Filters.gt("price", 0),
                        Filters.lt("price", 100)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "storeProducts_$1-5_US",
                "store_products",
                Filters.and(
                       // Filters.eq("store_id", "39216"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.gt("limit_per_order",5),
                        Filters.gte("price", 100),
                        Filters.lte("price", 500)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "storeProducts_$5-10_US",
                "store_products",
                Filters.and(
                        //Filters.eq("store_id", "39216"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.ne("name", "Takis Fuego Corn Tortilla Chips 9.9oz"),
                        Filters.gt("limit_per_order",5),
                        Filters.gte("price", 500),
                        Filters.lte("price", 1000)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "storeProducts_>$10_US",
                "store_products",
                Filters.and(
                        //Filters.eq("store_id", "39216"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.gt("limit_per_order",5),
                        Filters.gt("price", 1000)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "storeProducts_$0-1_CA",
                "store_products",
                Filters.and(
                        // Filters.eq("store_id", "39216"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.gt("limit_per_order",5),
                        Filters.gt("price", 0),
                        Filters.lt("price", 100)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "storeProducts_$1-5_CA",
                "store_products",
                Filters.and(
                        // Filters.eq("store_id", "39216"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.gt("limit_per_order",5),
                        Filters.gte("price", 100),
                        Filters.lte("price", 500)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "storeProducts_$5-10_CA",
                "store_products",
                Filters.and(
                        //Filters.eq("store_id", "39216"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.ne("name", "Cheese Pizza - 2 SLICES"),
                        Filters.gt("limit_per_order",5),
                        Filters.gte("price", 500),
                        Filters.lte("price", 1000)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "storeProducts_>$10_CA",
                "store_products",
                Filters.and(
                        //Filters.eq("store_id", "39216"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.gt("limit_per_order",5),
                        Filters.gt("price", 1000)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "promo_storeLevelBuyXGeyY_US",
                "promo_engine_promos",
                Filters.and(
                        //Filters.eq("store_id", "39216"),
                        Filters.eq("store", "26369"),
                        Filters.eq("store", "39216"),
                        Filters.eq("marketing.desc", "Buy David Get RnchSnflwr")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")            // sorting
        ));
        queries.add(new QueryDefinitions(
                "promo_MinAndMax_US",
                "promo_engine_promos",
                Filters.and(
                        //Filters.eq("store_id", "39216"),
                        Filters.eq("name", "7NOW_April_ProductDiscount_Min&MaxRange- Do not edit")
                ),
                Projections.include("items", "marketing.desc", "rewards.amount", "rewards.quantity", "condition_slins", "rewards.slin", "limit","marketing.min_basket_value"),
                Sorts.descending("_id")            // sorting
        ));
        queries.add(new QueryDefinitions(
                "availableProducts_38463",
                "store_products",
                Filters.and(
                         Filters.eq("store_id", "38463"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.gt("limit_per_order",5)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "availableProducts_39216",
                "store_products",
                Filters.and(
                        Filters.eq("store_id", "39216"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.exists("subcategory", true),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.gt("limit_per_order",5)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "availableProductsSNAP_38077",
                "store_products",
                Filters.and(
                        Filters.eq("store_id", "38077"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.in("subcategory", "Slurpee","Energy", "Soda1", "Sports Drink"),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.eq("isFoodStampAllowed", true)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "availableProductsSNAP_38463",
                "store_products",
                Filters.and(
                        Filters.eq("store_id", "38463"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.in("subcategory", "Slurpee","Energy", "Soda1", "Sports Drink"),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.eq("isFoodStampAllowed", true)
                        ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "availableProductsSNAP_32107",
                "store_products",
                Filters.and(
                        Filters.eq("store_id", "32107"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.in("subcategory", "Slurpee","Energy", "Soda1", "Sports Drink"),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.eq("isFoodStampAllowed", true)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "availableProductsSNAP_33336",
                "store_products",
                Filters.and(
                        Filters.eq("store_id", "33336"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.in("subcategory", "Slurpee","Energy", "Soda1", "Sports Drink"),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.eq("isFoodStampAllowed", true)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
        queries.add(new QueryDefinitions(
                "availableProductsSNAP_33369",
                "store_products",
                Filters.and(
                        Filters.eq("store_id", "33369"),
                        Filters.eq("availabilityMessage", "Available"),
                        Filters.eq("age_restricted", false),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.in("subcategory", "Slurpee","Energy", "Soda1", "Sports Drink"),
                        Filters.not(regex("name", Pattern.compile("['’()]"))),
                        Filters.ne("name", "Test Bundle 1"),
                        Filters.eq("isFoodStampAllowed", true)
                ),
                Projections.include("name", "availableQuantity","product_id","upc","price"),// projection
                Sorts.descending("availableQuantity")              // sorting
        ));
    }

    public static QueryRepository getInstance(){
        return instance;
    }

    public List<QueryDefinitions> getQueries(){
        return queries;
    }

    public QueryDefinitions getQueryDefinitionsByCategory(String category){
        for(QueryDefinitions q: queries){
            if (q.getCategories().equalsIgnoreCase(category)){
                return q;
            }
        }
        return null;
    }
}
