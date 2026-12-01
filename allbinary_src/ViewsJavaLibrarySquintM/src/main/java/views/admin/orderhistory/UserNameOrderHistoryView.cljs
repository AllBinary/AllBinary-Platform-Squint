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
;; package views.admin.orderhistory

(ns UserNameOrderHistoryView (:require-macros [JR]))

(JR/register 'UserNameOrderHistoryView 'HttpStoreComponentView '[ValidationComponentInterface DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :shipped nil)
  (JR/fdefault this :partiallyShipped nil)
  (JR/fdefault this :processing nil)
  (JR/fdefault this :preprocessing nil)
  (JR/fdefault this :cancelled nil)
  (JR/fdefault this :ON nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :ON "on")
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :request (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0))
        (JR/fset this :userName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'UserData "USERNAME")))
        (JR/fset this :preprocessing (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "PREPROCESSINGNAME")))
        (JR/fset this :shipped (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "SHIPPEDNAME")))
        (JR/fset this :partiallyShipped (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "PARTIALLYSHIPPEDNAME")))
        (JR/fset this :processing (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "PROCESSINGNAME")))
        (JR/fset this :cancelled (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "CANCELLEDNAME"))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'UserNameOrderHistoryView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let []
        (JR/invoke this :jm_addDomNodeInterface_1 this)))

    
(defn jm_view_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_orderHistoryEntity (volatile! nil) l_orderReviewVector (volatile! nil) l_size (volatile! nil) l_orderHistory (volatile! nil) l_orderHistoryNode (volatile! nil) l_orderNode (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'OrderData "ORDERS")))
            (vreset! l_orderHistoryEntity (OrderHistoryEntity/jnew_0))
            (vreset! l_orderReviewVector (JR/invoke @l_orderHistoryEntity :jm_getOrders_1 (JR/fget this :userName)))
            (vreset! l_size (JR/invoke @l_orderReviewVector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_orderHistory (JR/invoke @l_orderReviewVector :jm_get_1 @l_index))
                (vreset! l_orderHistoryNode (JR/invoke @l_orderHistory :jm_toXmlNode_1 @l_document))
                (vreset! l_orderNode (JR/invoke @l_document :jm_createElement_1 (JR/invoke @l_orderHistory :jm_getPaymentMethod_0)))
                (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_orderHistory :jm_toXmlNode_1 @l_document))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Attempt to View a users order history" this "view")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "PREPROCESSINGNAME") (JR/sget 'OrderHistoryData "PREPROCESSING")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "PROCESSINGNAME") (JR/sget 'OrderHistoryData "PROCESSING")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "CANCELLEDNAME") (JR/sget 'OrderHistoryData "CANCELLED")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "PARTIALLYSHIPPEDNAME") (JR/sget 'OrderHistoryData "PARTIALLYSHIPPED")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "SHIPPEDNAME") (JR/sget 'OrderHistoryData "SHIPPED")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'GLOBALS2 "VIEWNAME") (JR/sget 'GLOBALS2 "VIEW")))
            (JR/jreturn @l_node))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XSLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "toXmlNode" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'UserNameOrderHistoryView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_isValid_0 [this]
  (let [](JR/method
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Started" this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
        (if (JR/eq (JR/invoke (JR/scall 'UserName :jm_getInstance_0) :jm_isValid_1 (JR/fget this :userName)) true)
            (do
            (JR/jreturn true)))
        false)))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'UserNameOrderHistoryView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let [](JR/method
        (if (nil? (JR/fget this :userName))
            (do
            (JR/jreturn "No User Name Specified<br />")))
        (if (JR/eq (JR/invoke (JR/scall 'UserName :jm_getInstance_0) :jm_isValid_1 (JR/fget this :userName)) false)
            (do
            (JR/jreturn "Invalid User Name<br />")))
        "Unknown Error<br />")))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'HttpStoreComponentView this :jm_getTransformInfoInterface_0)))



