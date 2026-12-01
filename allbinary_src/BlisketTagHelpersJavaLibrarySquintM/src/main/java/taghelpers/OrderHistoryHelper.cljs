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
;; package taghelpers

(ns OrderHistoryHelper (:require-macros [JR]))

(JR/register 'OrderHistoryHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :propertiesHashMap nil)
  (JR/fdefault this :pageContext nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :streetAddress nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :groupId nil)
  (JR/fdefault this :status nil)
  (JR/fdefault this :newStatus nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_storeName (volatile! nil)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :propertiesHashMap @l_propertiesHashMap)
        (JR/fset this :pageContext @l_pageContext)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (vreset! l_storeName (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (JR/fset this :newStatus (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/sget 'OrderHistoryData "STATUS")))
        (if (some? @l_storeName)
            (do
            (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName))))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'OrderHistoryHelper)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :id (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderData "ID")))
        (JR/fset this :groupId (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingMethodData "GROUP")))
        (if (nil? (JR/fget this :newStatus))
            (do
            (JR/fset this :newStatus (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "STATUS")))))))

    
(defn jm_setOrderStatus_0 [this]
  (let [ l_success (volatile! nil) l_orderReviewInterface (volatile! nil) l_status (volatile! nil) l_orderHistoryEntityInterface (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success (str (JR/s "Status successfully set to: ") (JR/s (JR/fget this :status))))
            (vreset! l_orderReviewInterface (JR/scall 'OrderHistoryFactory :jm_getInstance_1 (JR/fget this :id)))
            (vreset! l_status (JR/invoke @l_orderReviewInterface :jm_getStatus_0))
            (if (== (JR/invoke @l_status :jm_compareTo_1 (JR/sget 'OrderHistoryData "CANCELLED")) 0)
                (do
                (JR/jreturn (str (JR/s (str (JR/s "Order ") (JR/s (JR/fget this :id)))) (JR/s " Already Cancelled<br/>"))))
                (if (== (JR/invoke @l_status :jm_compareTo_1 (JR/sget 'OrderHistoryData "SHIPPED")) 0)
                (do
                (JR/jreturn (str (JR/s (str (JR/s "Order ") (JR/s (JR/fget this :id)))) (JR/s " Already Shipped. You can't cancel a shipped order.<br/>"))))
                (if (== (JR/invoke @l_status :jm_compareTo_1 (JR/sget 'OrderHistoryData "PREPROCESSING")) 0)
                (do
                (JR/jreturn (str (JR/s (str (JR/s "Order ") (JR/s (JR/fget this :id)))) (JR/s " has been cancelled.<br/>"))))
                (if (== (JR/invoke @l_status :jm_compareTo_1 (JR/sget 'OrderHistoryData "PARTIALLYSHIPPED")) 0)
                (do
                (JR/jreturn (str (JR/s (str (JR/s "Order ") (JR/s (JR/fget this :id)))) (JR/s " Partially Shipped. You can cancel unshipped items, but not the whole order.<br/>"))))
                (if (== (JR/invoke @l_status :jm_compareTo_1 (JR/sget 'OrderHistoryData "PROCESSING")) 0)
                (do
                (vreset! l_orderHistoryEntityInterface (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0))
                (JR/invoke @l_orderHistoryEntityInterface :jm_setStatus_2 (JR/fget this :id) (JR/fget this :newStatus))
                (JR/jreturn (str (JR/s (str (JR/s "Order ") (JR/s (JR/fget this :id)))) (JR/s " has been cancelled.<br/>")))))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "setOrderStatus()")))
            (JR/jreturn "Error Setting Order Status"))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set order status")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setOrderStatus()" @l_e)))
            (JR/jreturn (str (JR/s (str (JR/s (str (JR/s (str (JR/s @l_error) (JR/s "<br/>"))) (JR/s "Exception: "))) (JR/s @l_e))) (JR/s "<br/>")))) :else (throw jt))))))))



