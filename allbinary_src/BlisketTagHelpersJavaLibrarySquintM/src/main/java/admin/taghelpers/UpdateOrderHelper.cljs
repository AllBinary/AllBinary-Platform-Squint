;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package admin.taghelpers

(ns UpdateOrderHelper (:require-macros [JR]))

(JR/register 'UpdateOrderHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :entryId nil)
  (JR/fdefault this :orderId nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :shipDate nil)
  (JR/fdefault this :orderDate nil)
  (JR/fdefault this :transDate nil)
  (JR/fdefault this :cancelDate nil)
  (JR/fdefault this :status nil)
  (JR/fdefault this :paymentMethod nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :type nil)
  (JR/fdefault this :expiration nil)
  (JR/fdefault this :number nil)
  (JR/fdefault this :encryption nil)
  (JR/fdefault this :billingName nil)
  (JR/fdefault this :billingStreet nil)
  (JR/fdefault this :billingCity nil)
  (JR/fdefault this :billingState nil)
  (JR/fdefault this :billingCode nil)
  (JR/fdefault this :billingCountry nil)
  (JR/fdefault this :shippingName nil)
  (JR/fdefault this :shippingStreet nil)
  (JR/fdefault this :shippingCity nil)
  (JR/fdefault this :shippingState nil)
  (JR/fdefault this :shippingCode nil)
  (JR/fdefault this :shippingCountry nil)
  (JR/fdefault this :shippingMethodName nil)
  (JR/fdefault this :subTotal nil)
  (JR/fdefault this :shippingCost nil)
  (JR/fdefault this :tax nil)
  (JR/fdefault this :total nil)
  (JR/fdefault this :special nil)
  (JR/fdefault this :userComment nil)
  (JR/fdefault this :userCancelComment nil)
  (JR/fdefault this :storeComment nil)
  (JR/fdefault this :storeCancelComment nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'UpdateOrderHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :entryId (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ID)))
        (JR/fset this :orderId (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderData "ID")))
        (JR/fset this :userName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'UserData "USERNAME")))
        (JR/fset this :storeName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (JR/fset this :shipDate (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "SHIPPEDDATE")))
        (JR/fset this :orderDate (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "ORDERDATE")))
        (JR/fset this :transDate (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "TRANSDATE")))
        (JR/fset this :cancelDate (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "CANCELDATE")))
        (JR/fset this :status (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "STATUS")))
        (JR/fset this :paymentMethod (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'PaymentData "METHOD")))
        (JR/fset this :name (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'PaymentData "NAME")))
        (JR/fset this :type (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'PaymentData "TYPE")))
        (JR/fset this :expiration (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'PaymentData "EXPIRATION")))
        (JR/fset this :number (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'PaymentData "NUMBER")))
        (JR/fset this :encryption (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENCRYPTION)))
        (JR/fset this :billingName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BillingAddressData "NAME")))
        (JR/fset this :billingStreet (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BillingAddressData "STREET")))
        (JR/fset this :billingCity (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BillingAddressData "CITY")))
        (JR/fset this :billingState (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BillingAddressData "STATE")))
        (JR/fset this :billingCode (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BillingAddressData "CODE")))
        (JR/fset this :billingCountry (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BillingAddressData "COUNTRY")))
        (JR/fset this :shippingName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingAddressData "NAME")))
        (JR/fset this :shippingStreet (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingAddressData "STREET")))
        (JR/fset this :shippingCity (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingAddressData "CITY")))
        (JR/fset this :shippingState (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingAddressData "STATE")))
        (JR/fset this :shippingCode (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingAddressData "CODE")))
        (JR/fset this :shippingCountry (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingAddressData "COUNTRY")))
        (JR/fset this :shippingMethodName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingMethodData "NAME")))
        (JR/fset this :subTotal (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "SUBTOTAL")))
        (JR/fset this :shippingCost (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "SHIPPINGCOST")))
        (JR/fset this :tax (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "TAX")))
        (JR/fset this :total (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "TOTAL")))
        (JR/fset this :special (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :SPECIAL)))
        (JR/fset this :userComment (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderData "CUSTOMERCOMMENT")))
        (JR/fset this :userCancelComment (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderData "CUSTOMERCANCELCOMMENT")))
        (JR/fset this :storeComment (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderData "STORECOMMENT")))
        (JR/fset this :storeCancelComment (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderData "STORECANCELCOMMENT")))))

    
(defn jm_update_0 [this]
  (let [ l_success (volatile! nil) l_orderHashMap (volatile! nil) l_whereHashMap (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Successful update")
            (vreset! l_orderHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ID) (JR/fget this :entryId))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderData "ID") (JR/fget this :orderId))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/fget this :storeName))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderHistoryData "SHIPPEDDATE") (JR/fget this :shipDate))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderHistoryData "ORDERDATE") (JR/fget this :orderDate))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderHistoryData "TRANSDATE") (JR/fget this :transDate))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderHistoryData "CANCELDATE") (JR/fget this :cancelDate))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderHistoryData "STATUS") (JR/fget this :status))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'PaymentData "METHOD") (JR/fget this :paymentMethod))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'PaymentData "NAME") (JR/fget this :name))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'PaymentData "TYPE") (JR/fget this :type))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'PaymentData "EXPIRATION") (JR/fget this :expiration))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'BillingAddressData "NAME") (JR/fget this :billingName))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'BillingAddressData "STREET") (JR/fget this :billingStreet))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'BillingAddressData "CITY") (JR/fget this :billingCity))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'BillingAddressData "STATE") (JR/fget this :billingState))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'BillingAddressData "CODE") (JR/fget this :billingCode))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'BillingAddressData "COUNTRY") (JR/fget this :billingCountry))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'ShippingAddressData "NAME") (JR/fget this :shippingName))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'ShippingAddressData "STREET") (JR/fget this :shippingStreet))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'ShippingAddressData "CITY") (JR/fget this :shippingCity))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'ShippingAddressData "STATE") (JR/fget this :shippingState))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'ShippingAddressData "CODE") (JR/fget this :shippingCode))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'ShippingAddressData "COUNTRY") (JR/fget this :shippingCountry))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'ShippingMethodData "NAME") (JR/fget this :shippingMethodName))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderHistoryData "SUBTOTAL") (JR/fget this :subTotal))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderHistoryData "SHIPPINGCOST") (JR/fget this :shippingCost))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderHistoryData "TAX") (JR/fget this :tax))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderHistoryData "TOTAL") (JR/fget this :total))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :SPECIAL) (JR/fget this :special))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderData "CUSTOMERCOMMENT") (JR/fget this :userComment))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderData "CUSTOMERCANCELCOMMENT") (JR/fget this :userCancelComment))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderData "STORECOMMENT") (JR/fget this :storeComment))
            (JR/invoke @l_orderHashMap :jm_put_2 (JR/sget 'OrderData "STORECANCELCOMMENT") (JR/fget this :storeCancelComment))
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'OrderData "ID") (JR/fget this :orderId))
            (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_update_2 @l_whereHashMap @l_orderHashMap)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "update()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to update order table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "update()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



