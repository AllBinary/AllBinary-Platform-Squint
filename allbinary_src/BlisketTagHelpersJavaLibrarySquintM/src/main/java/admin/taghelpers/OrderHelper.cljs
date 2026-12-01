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

(ns OrderHelper (:require-macros [JR]))

(JR/register 'OrderHelper 'TagHelper '[])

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
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_storeName (volatile! nil)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :propertiesHashMap @l_propertiesHashMap)
        (JR/fset this :pageContext @l_pageContext)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (vreset! l_storeName (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_storeName))
            (do
            (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName))))
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext))))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'OrderHelper)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_setPaymentGateway_0 [this]
  (let [ l_paymentGatewayBoolean (volatile! nil) l_orderInterface (volatile! nil) l_requestPaymentGateway (volatile! nil) l_paymentGatewayEntityInterface (volatile! nil) l_paymentTypeVector (volatile! nil) l_paymentType (volatile! nil) l_paymentGatewayInterface (volatile! nil) l_paymentGateway (volatile! nil) l_stringBuffer (volatile! nil) l_ex (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentGatewayBoolean false)
            (vreset! l_orderInterface (JR/invoke (JR/fget this :weblisketSession) :jm_getOrder_0))
            (vreset! l_requestPaymentGateway (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME"))))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_requestPaymentGateway))
                (do
                (JR/invoke (JR/fget this :weblisketSession) :jm_setPaymentMethod_1 @l_requestPaymentGateway)
                (JR/invoke @l_orderInterface :jm_setPaymentMethod_1 @l_requestPaymentGateway)
                (vreset! l_paymentGatewayBoolean true)))
            (vreset! l_paymentGatewayEntityInterface (JR/scall 'PaymentGatewayEntityFactory :jm_getInstance_0))
            (vreset! l_paymentTypeVector (JR/invoke @l_paymentGatewayEntityInterface :jm_findPaymentTypeVectorByStore_1 (JR/invoke (JR/fget this :weblisketSession) :jm_getStoreName_0)))
            (if (== (JR/invoke @l_paymentTypeVector :jm_size_0) 1)
                (do
                (vreset! l_paymentType (JR/invoke @l_paymentTypeVector :jm_get_1 0))
                (vreset! l_paymentGatewayInterface (JR/invoke @l_paymentGatewayEntityInterface :jm_getPaymentGatewayInterface_2 (JR/invoke (JR/fget this :weblisketSession) :jm_getStoreName_0) @l_paymentType))
                (vreset! l_paymentGateway (JR/invoke @l_paymentGatewayInterface :jm_getName_0))
                (JR/invoke (JR/fget this :weblisketSession) :jm_setPaymentMethod_1 @l_paymentGateway)
                (JR/invoke @l_orderInterface :jm_setPaymentMethod_1 @l_paymentGateway)
                (vreset! l_paymentGatewayBoolean true)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Successfully set PaymentGateway Order: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_orderInterface :jm_getId_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_orderInterface :jm_getPaymentMethod_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "setPaymentGateway()")))
            (JR/jreturn @l_paymentGatewayBoolean))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Failed to set PaymentGateway for Order: ")
                (try (do
                    (vreset! l_orderInterface (JR/invoke (JR/fget this :weblisketSession) :jm_getOrder_0))
                    (if (some? @l_orderInterface)
                        (do
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_orderInterface :jm_getId_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_orderInterface :jm_getPaymentMethod_0)))))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_ex je)
                    (JR/invoke @l_stringBuffer :jm_append_1 " Exception Getting")) :else (throw jt)))))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) this "setPaymentGateway()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_process_0 [this]
  (let [ l_order (volatile! nil) l_result (volatile! nil) l_stringBuffer (volatile! nil) l_ex (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_order (JR/invoke (JR/fget this :weblisketSession) :jm_getOrder_0))
            (JR/invoke @l_order :jm_setStoreName_1 (JR/invoke (JR/fget this :storeFrontInterface) :jm_getName_0))
            (vreset! l_result (JR/invoke (JR/scall 'OrderProcessorUtil :jm_getInstance_0) :jm_process_2 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0) @l_order))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Successfully Processed Order: ") (JR/s @l_result)) this "processOrder()")))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Failed to Process Order: ")
            (try (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/fget this :weblisketSession) :jm_getOrder_0) :jm_getId_0)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_ex je)
                (JR/invoke @l_stringBuffer :jm_append_1 " Exception Getting Id")) :else (throw jt)))))
            (vreset! l_error (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



