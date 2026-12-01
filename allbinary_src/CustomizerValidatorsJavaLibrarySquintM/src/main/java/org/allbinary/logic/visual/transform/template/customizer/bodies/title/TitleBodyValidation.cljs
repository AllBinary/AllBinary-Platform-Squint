;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 leIIgal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.visual.transform.template.customizer.bodies.title

(ns TitleBodyValidation (:require-macros [JR]))

(JR/register 'TitleBodyValidation 'Validation '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :body nil)
  (JR/fdefault this :titleValidation nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let [ l_stringUtil (volatile! nil)]
    (Validation/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/fset this :body (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/fset this :titleValidation (TitleNotRequiredValidation/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TitleBodyValidation)] (jinit_0 o) o))

    
(defn jinit_1_oLorg_w3c_dom_Document_ [this p_document]
  (let [ l_document (volatile! p_document) l_nodeList (volatile! nil) l_aBodyNode (volatile! nil) l_aBodyValueNode (volatile! nil) l_titleNode (volatile! nil) l_index (volatile! nil)]
    (Validation/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) this "Constructor(document)")))
        (vreset! l_nodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/fget (JR/scall 'BodyData :jm_getInstance_0) :NAME)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_aBodyNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (vreset! l_aBodyValueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DomData "VALUE") (JR/invoke @l_aBodyNode :jm_getChildNodes_0)))
            (JR/fset this :body (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_aBodyValueNode))
            (vreset! l_titleNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :NAME) (JR/invoke @l_aBodyNode :jm_getChildNodes_0)))
            (JR/fset this :titleValidation (TitleNotRequiredValidation/jnew_1 @l_titleNode))
            (if (> @l_index 1)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "To Many Body Nodes" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))))))
  this)

(declare jinit_1_oLorg_w3c_dom_Document_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Document;" jinit_1_oLorg_w3c_dom_Document_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_document ]
  (let [o (JR/alloc 'TitleBodyValidation)] (jinit_1 o p_document) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    (Validation/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "Constructor(hashmap)")))
        (JR/invoke this :jm_getFormData_1 @l_hashMap))
  this)

    
(defn jm_getFormData_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
        (JR/fset this :body (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'BodyData :jm_getInstance_0) :NAME)))
        (JR/fset this :titleValidation (TitleNotRequiredValidation/jnew_1 @l_hashMap))))
(JR/signature 'TitleBodyValidation :jm_getFormData_1 "Ljava/util/HashMap;" 'jm_getFormData_1)

    
(defn jm_isValid_0 [this]
  (let [ l_isValid (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_isValid true)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "TitleBodyValidation" this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidNotRequired_3 (JR/fget this :body) (JR/fget (JR/scall 'BodyData :jm_getInstance_0) :MIN) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (vreset! l_isValid false)))
            (if (not (JR/invoke (JR/invoke (JR/fget this :titleValidation) :jm_isValid_0) :jm_booleanValue_0))
                (do
                (vreset! l_isValid false)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TitleBodyValidation: ") (JR/s @l_isValid)) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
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
            (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Error: Data submitted is < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget (JR/scall 'BodyData :jm_getInstance_0) :MIN))
                (JR/invoke @l_stringBuffer :jm_append_1 " or > ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXBLOB")))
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
(JR/signature 'TitleBodyValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Title Body: ") (JR/s (JR/fget this :body))) this "toXmlNode(document)")))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'BodyData :jm_getInstance_0) :NAME) (JR/fget this :body)))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke (JR/fget this :titleValidation) :jm_toXmlNode_1 @l_document))
        @l_node))
(JR/signature 'TitleBodyValidation :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



