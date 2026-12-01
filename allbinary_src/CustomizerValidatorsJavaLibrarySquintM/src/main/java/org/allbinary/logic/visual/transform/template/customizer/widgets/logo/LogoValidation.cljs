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
;; package org.allbinary.logic.visual.transform.template.customizer.widgets.logo

(ns LogoValidation (:require-macros [JR]))

(JR/register 'LogoValidation 'Validation '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :logoFileItem nil)
  (JR/fdefault this :logoAbPath nil)
  (JR/fdefault this :logoFile nil)
  (JR/fdefault this :isFile false)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :isFile false)
        (JR/fset this :logoAbPath nil)
        (JR/fset this :logoFile nil))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LogoValidation)] (jinit_0 o) o))

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :isFile false)
        (JR/fset this :logoAbPath (AbPath/jnew_2 (JR/invoke (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :IMAGEPATH) (JR/invoke @l_node :jm_getChildNodes_0)) :jm_getNodeValue_0) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/fset this :logoFile (JR/invoke (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :IMAGEFILENAME) (JR/invoke @l_node :jm_getChildNodes_0)) :jm_getNodeValue_0)))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'LogoValidation)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :isFile true)
        (JR/invoke this :jm_getFormData_1 @l_hashMap))
  this)

    
(defn jm_getFormData_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_stringBuffer (volatile! nil)]
        (JR/fset this :logoFileItem (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :IMAGE)))
        (JR/fset this :logoAbPath (AbPath/jnew_2 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :IMAGEPATH)) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (if (some? (JR/fget this :logoFileItem))
            (do
            (JR/fset this :logoFile (JR/invoke (JR/scall 'HttpRequestUtil :jm_getInstance_0) :jm_generateFileName_1 (JR/invoke (JR/fget this :logoFileItem) :jm_getName_0)))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "HashMap: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_hashMap))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nLogoFileName: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :logoFile))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "getFormData()")))))
(JR/signature 'LogoValidation :jm_getFormData_1 "Ljava/util/HashMap;" 'jm_getFormData_1)

    
(defn jm_isValid_0 [this]
  (let [ l_valid (volatile! nil) l_fileData (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_valid true)
            (vreset! l_fileData (JR/scall 'FileData :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "LogoValidation" this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :logoAbPath)) 0 512))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "logoPath is invalid: ") (JR/s (JR/to-string-of (JR/fget this :logoAbPath)))) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 (JR/fget this :logoFile) (JR/fget @l_fileData :MINLEN) (JR/fget @l_fileData :MAXLEN)))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "logoFile is invalid: ") (JR/s (JR/fget this :logoFile))) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (if (JR/fget this :isFile)
                (do
                (if (nil? (JR/fget this :logoFileItem))
                    (do
                    (JR/jreturn false)))
                (if (or (> (JR/invoke (JR/fget this :logoFileItem) :jm_getSize_0) (JR/fget @l_fileData :MAXIMAGEFILESIZE)) (< (JR/invoke (JR/fget this :logoFileItem) :jm_getSize_0) (JR/fget @l_fileData :MINIMAGEFILESIZE)))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Image File Is Not The Right Size. ") (JR/s (JR/fget @l_fileData :MINIMAGEFILESIZE)))) (JR/s "< > "))) (JR/s (JR/fget @l_fileData :MAXIMAGEFILESIZE))) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                    (JR/jreturn false)))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Logo Validation: ") (JR/s @l_valid)) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (JR/jreturn @l_valid))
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
            (JR/invoke @l_stringBuffer :jm_append_1 "Logo is not valid.")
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
(JR/signature 'LogoValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_stringUtil (volatile! nil) l_hashMap (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :IMAGE) (JR/fget @l_stringUtil :EMPTY_STRING))
        (if (some? (JR/fget this :logoFile))
            (do
            (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :IMAGEPATH) (JR/to-string-of (JR/fget this :logoAbPath)))
            (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :IMAGEFILENAME) (JR/fget this :logoFile)))
            (do
            (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :IMAGEPATH) nil)
            (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :IMAGEFILENAME) (JR/fget this :logoFile))))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
        (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'LogoData :jm_getInstance_0) :NAME) @l_hashMap)))
(JR/signature 'LogoValidation :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_processLogoFile_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Processing logoFile: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :logoAbPath)))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :logoFile))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "processLogoFile()")))
        (JR/invoke (LogoImageFileUtil/jnew_2 (JR/fget this :logoAbPath) (JR/fget this :logoFile)) :jm_saveFiles_1 (JR/fget this :logoFileItem))))



