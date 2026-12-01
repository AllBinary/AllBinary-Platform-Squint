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
;; package org.allbinary.logic.visual.transform.template.customizer.includes.style.css.template.retail

(ns CssStyleValidation (:require-macros [JR]))

(JR/register 'CssStyleValidation 'Validation '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :cssStyleElementVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :cssStyleElementVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CssStyleValidation)] (jinit_0 o) o))

    
(defn jinit_1_oLorg_w3c_dom_Document_ [this p_document]
  (let [ l_document (volatile! p_document)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :cssStyleElementVector (JR/invoke (JR/scall 'StylesValidationFactory :jm_getInstance_0) :jm_getInstance_1 @l_document)))
  this)

(declare jinit_1_oLorg_w3c_dom_Document_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Document;" jinit_1_oLorg_w3c_dom_Document_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_document ]
  (let [o (JR/alloc 'CssStyleValidation)] (jinit_1 o p_document) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :cssStyleElementVector (JR/scall 'StylesValidationFactory :jm_getInstance_1 @l_hashMap)))
  this)

    
(defn jm_isValid_0 [this]
  (let [ l_isValid (volatile! nil) l_size (volatile! nil) l_styleValidationInterface (volatile! nil) l_i (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_isValid true)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (vreset! l_size (JR/invoke (JR/fget this :cssStyleElementVector) :jm_size_0))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                (vreset! l_styleValidationInterface (JR/invoke (JR/fget this :cssStyleElementVector) :jm_get_1 @l_i))
                (if (not (JR/invoke (JR/invoke @l_styleValidationInterface :jm_isValid_0) :jm_booleanValue_0))
                    (do
                    (vreset! l_isValid false)))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "End: ") (JR/s @l_isValid)) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (JR/jreturn @l_isValid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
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
(JR/signature 'CssStyleValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_styleNode (volatile! nil) l_size (volatile! nil) l_styleDomNodeInterface (volatile! nil) l_i (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'StylesData :jm_getInstance_0) :NAME)))
        (vreset! l_styleNode (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'StyleData :jm_getInstance_0) :NAME)))
        (JR/invoke @l_node :jm_appendChild_1 @l_styleNode)
        (vreset! l_size (JR/invoke (JR/fget this :cssStyleElementVector) :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_styleDomNodeInterface (JR/invoke (JR/fget this :cssStyleElementVector) :jm_get_1 @l_i))
            (JR/invoke @l_styleNode :jm_appendChild_1 (JR/invoke @l_styleDomNodeInterface :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'CssStyleValidation :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



