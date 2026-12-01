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
;; package views.admin.payment.gateways

(ns PaymentGatewaysView (:require-macros [JR]))

(JR/register 'PaymentGatewaysView 'HttpStoreComponentView '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :paymentGatewayVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_transformInfoInterface p_gatewayVector]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_gatewayVector (volatile! p_gatewayVector)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :paymentGatewayVector @l_gatewayVector))
  this)

(defn jnew_2 [p_transformInfoInterface p_gatewayVector ]
  (let [o (JR/alloc 'PaymentGatewaysView)] (jinit_2 o p_transformInfoInterface p_gatewayVector) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_storeName (volatile! nil) l_paymentGatewaysNode (volatile! nil) l_size (volatile! nil) l_paymentType (volatile! nil) l_hashMap (volatile! nil) l_paymentGatewayNode (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_storeName (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0))
            (vreset! l_paymentGatewaysNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'PaymentGatewaysData "NAME")))
            (vreset! l_size (JR/invoke (JR/fget this :paymentGatewayVector) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_paymentType (JR/invoke (JR/fget this :paymentGatewayVector) :jm_get_1 @l_index))
                (vreset! l_hashMap (JR/invoke @l_paymentType :jm_toHashMap_0))
                (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT) (JR/invoke (JR/invoke (JR/invoke (JR/scall 'PaymentTypeUtil :jm_getInstance_0) :jm_getDefault_1 @l_storeName) :jm_getBasicPaymentType_0) :jm_getName_0))
                (vreset! l_paymentGatewayNode (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) @l_hashMap))
                (JR/invoke @l_paymentGatewaysNode :jm_appendChild_1 @l_paymentGatewayNode)))
            (JR/jreturn @l_paymentGatewaysNode))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XSLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "toXmlNode" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'PaymentGatewaysView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let []
        (JR/invoke this :jm_addDomNodeInterface_1 this)))

    
(defn jm_view_0 [this]
  (let [ l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to view payment gateways")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



