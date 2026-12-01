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
;; package org.allbinary.business.user.commerce.shipping.modules

(ns BasicWeightShippingModuleView (:require-macros [JR]))

(JR/register 'BasicWeightShippingModuleView 'BasicWeightShippingModule '[DomNodeInterface])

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

    
(defn jinit_0 [this]
  (let []
    (BasicWeightShippingModule/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicWeightShippingModuleView)] (jinit_0 o) o))

    
(defn jm_isValid_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'BasicWeightShippingModuleView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let []
        nil))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_shippingMethodNode (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_shippingMethodNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'ShippingMethodData "NAME")))
            (JR/invoke @l_shippingMethodNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'ShippingMethodData "NAME") (JR/invoke this :jm_getName_0)))
            (JR/invoke @l_shippingMethodNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'ShippingMethodData "DESCRIPTION") (JR/invoke this :jm_getDescription_0)))
            (JR/jreturn @l_shippingMethodNode))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "toXmlNode" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'BasicWeightShippingModuleView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let [ l_document (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
            (JR/jreturn @l_document))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "toXmlDoc" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_view_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))



