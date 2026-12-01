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
;; package org.allbinary.logic.visual.transform.template.customizer.hedges.heading

(ns HeadingValidation (:require-macros [JR]))

(JR/register 'HeadingValidation 'Validation '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :title nil)
  (JR/fdefault this :logo nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :title (TitleValidation/jnew_0))
        (JR/fset this :logo (LogoValidation/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HeadingValidation)] (jinit_0 o) o))

    
(defn jinit_1_oLorg_w3c_dom_Document_ [this p_document]
  (let [ l_document (volatile! p_document) l_headingNodeList (volatile! nil) l_titleNode (volatile! nil) l_logoNode (volatile! nil)]
    (Validation/jinit_0 this) (jinitfields this)
        (vreset! l_headingNodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/sget 'HeadingData "NAME")))
        (vreset! l_titleNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :NAME) (JR/invoke (JR/invoke @l_headingNodeList :jm_item_1 0) :jm_getChildNodes_0)))
        (vreset! l_logoNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :NAME) (JR/invoke (JR/invoke @l_headingNodeList :jm_item_1 0) :jm_getChildNodes_0)))
        (JR/fset this :title (TitleValidation/jnew_1 @l_titleNode))
        (JR/fset this :logo (LogoValidation/jnew_1 @l_logoNode)))
  this)

(declare jinit_1_oLorg_w3c_dom_Document_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Document;" jinit_1_oLorg_w3c_dom_Document_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_document ]
  (let [o (JR/alloc 'HeadingValidation)] (jinit_1 o p_document) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_getFormData_1 @l_hashMap))
  this)

    
(defn jm_getFormData_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
        (JR/fset this :title (TitleValidation/jnew_1 @l_hashMap))
        (JR/fset this :logo (LogoValidation/jnew_1 @l_hashMap))))
(JR/signature 'HeadingValidation :jm_getFormData_1 "Ljava/util/HashMap;" 'jm_getFormData_1)

    
(defn jm_isValid_0 [this]
  (let [ l_valid (volatile! nil) l_titleValid (volatile! nil) l_logoValid (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_valid true)
            (vreset! l_titleValid true)
            (vreset! l_logoValid true)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (if (not (JR/invoke (JR/invoke (JR/fget this :title) :jm_isValid_0) :jm_booleanValue_0))
                (do
                (vreset! l_titleValid false)))
            (if (not (JR/invoke (JR/invoke (JR/fget this :logo) :jm_isValid_0) :jm_booleanValue_0))
                (do
                (vreset! l_logoValid false))
                (do
                (JR/invoke (JR/fget this :logo) :jm_processLogoFile_0)))
            (if (and (not (JR/invoke @l_titleValid :jm_booleanValue_0)) (not (JR/invoke @l_logoValid :jm_booleanValue_0)))
                (do
                (vreset! l_valid false)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HeadingValidation: ") (JR/s @l_valid)) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (JR/jreturn @l_valid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_valid (volatile! nil) l_titleValid (volatile! nil) l_logoValid (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_valid true)
            (vreset! l_titleValid true)
            (vreset! l_logoValid true)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (not (JR/invoke (JR/invoke (JR/fget this :title) :jm_isValid_0) :jm_booleanValue_0))
                (do
                (vreset! l_titleValid false)))
            (if (not (JR/invoke (JR/invoke (JR/fget this :logo) :jm_isValid_0) :jm_booleanValue_0))
                (do
                (vreset! l_logoValid false)))
            (if (and (not (JR/invoke @l_titleValid :jm_booleanValue_0)) (not (JR/invoke @l_logoValid :jm_booleanValue_0)))
                (do
                (vreset! l_valid false)))
            (if (not (JR/invoke @l_valid :jm_booleanValue_0))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Include a title and/or logo for the header.")))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Validating Form")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'HeadingValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'HeadingData "NAME")))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke (JR/fget this :logo) :jm_toXmlNode_1 @l_document))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke (JR/fget this :title) :jm_toXmlNode_1 @l_document))
        @l_node))
(JR/signature 'HeadingValidation :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



