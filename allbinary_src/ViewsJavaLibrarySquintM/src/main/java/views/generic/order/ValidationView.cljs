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

(ns ValidationView (:require-macros [JR]))

(JR/register 'ValidationView 'OrderView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (OrderView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'ValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_valid (volatile! nil) l_orderItems (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_valid true)
            (if (JR/eq (JR/invoke (JR/fget this :order) :jm_isIdValid_0) false)
                (do
                (JR/jreturn false))
                (do
                (JR/fset this :orderHistory (JR/scall 'OrderHistoryFactory :jm_getInstance_1 (JR/invoke (JR/fget this :order) :jm_getId_0)))
                (if (or (nil? (JR/fget this :orderHistory)) (JR/eq (JR/invoke (JR/fget this :orderHistory) :jm_isValid_0) false))
                    (do
                    (JR/jreturn false)))
                (vreset! l_orderItems (OrderItemsEntity/jnew_0))
                (JR/fset this :basketReview (JR/invoke @l_orderItems :jm_getBasketReview_1 (JR/invoke (JR/fget this :order) :jm_getId_0)))
                (if (or (nil? (JR/fget this :basketReview)) (JR/eq (JR/invoke (JR/fget this :basketReview) :jm_isValid_0) false))
                    (do
                    (JR/jreturn false)))))
            (JR/jreturn @l_valid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_orderItems (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (JR/eq (JR/invoke (JR/fget this :order) :jm_isIdValid_0) false)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :order) :jm_getIdValidationInfo_0)))
                (do
                (JR/fset this :orderHistory (JR/scall 'OrderHistoryFactory :jm_getInstance_1 (JR/invoke (JR/fget this :order) :jm_getId_0)))
                (if (or (nil? (JR/fget this :orderHistory)) (JR/eq (JR/invoke (JR/fget this :orderHistory) :jm_isValid_0) false))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "Order History data error for: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :order) :jm_getId_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "<br />")))
                (vreset! l_orderItems (OrderItemsEntity/jnew_0))
                (JR/fset this :basketReview (JR/invoke @l_orderItems :jm_getBasketReview_1 (JR/invoke (JR/fget this :order) :jm_getId_0)))
                (if (nil? (JR/fget this :basketReview))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "Order Items data error - does not exist for: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :order) :jm_getId_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "<br />"))
                    (if (JR/eq (JR/invoke (JR/fget this :basketReview) :jm_isValid_0) false)
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "Order Items data error - not valid for: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :order) :jm_getId_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "<br />"))))))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Validating Form")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'ValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'OrderView this :jm_getTransformInfoInterface_0)))



