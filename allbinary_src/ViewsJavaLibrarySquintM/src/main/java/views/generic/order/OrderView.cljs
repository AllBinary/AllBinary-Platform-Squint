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
;; package views.generic.order

(ns OrderView (:require-macros [JR]))

(JR/register 'OrderView 'HttpStoreComponentView '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :order nil)
  (JR/fdefault this :orderHistory nil)
  (JR/fdefault this :basketReview nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :request (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'OrderView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_getFormData_0 [this]
  (let [ l_id (volatile! nil)]
        (vreset! l_id (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderData "ID")))
        (if (nil? @l_id)
            (do
            (vreset! l_id (JR/invoke (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getOrder_0) :jm_getId_0))))
        (JR/fset this :order (Order/jnew_1 (Basket/jnew_0)))
        (JR/invoke (JR/fget this :order) :jm_setId_1 @l_id)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_orderHistoryNode (volatile! nil) l_node (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_orderHistoryNode (JR/invoke (JR/fget this :orderHistory) :jm_toXmlNode_1 @l_document))
            (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/invoke (JR/fget this :orderHistory) :jm_getPaymentMethod_0)))
            (JR/invoke @l_orderHistoryNode :jm_appendChild_1 (JR/invoke (JR/fget this :basketReview) :jm_toXmlNode_1 @l_document))
            (JR/invoke @l_node :jm_appendChild_1 @l_orderHistoryNode)
            (JR/jreturn @l_node))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XSLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "toXmlNode" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'OrderView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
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



