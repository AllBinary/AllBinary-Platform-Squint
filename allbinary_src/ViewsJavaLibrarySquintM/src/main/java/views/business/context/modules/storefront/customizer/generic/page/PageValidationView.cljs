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
;; package views.business.context.modules.storefront.customizer.generic.page

(ns PageValidationView (:require-macros [JR]))

(JR/register 'PageValidationView 'PageView '[ValidationComponentInterface])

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
        (PageView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "PageViewValidation()"))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'PageValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_isValid (volatile! nil) l_transformInfoEntityInterface (volatile! nil) l_pageObjectConfigInterface (volatile! nil) l_allViewsToBeModifiedVector (volatile! nil) l_size (volatile! nil) l_transformInfoInterface (volatile! nil) l_viewNameOfViewToBeModified (volatile! nil) l_stringBuffer (volatile! nil) l_httpTransformInfoInterface (volatile! nil) l_specifiedTransformInfoInterface (volatile! nil) l_hashMap (volatile! nil) l_title (volatile! nil) l_pageValidation (volatile! nil) l_document (volatile! nil) l_documentString (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_isValid true)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (vreset! l_transformInfoEntityInterface (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
            (vreset! l_pageObjectConfigInterface (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getObjectConfigInterface_0))
            (vreset! l_allViewsToBeModifiedVector (JR/invoke @l_pageObjectConfigInterface :jm_getGroupTransforms_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Views To Be Modified: ") (JR/s (JR/invoke @l_allViewsToBeModifiedVector :jm_size_0))) this "get(transformInfoInterface)")))
            (vreset! l_size (JR/invoke @l_allViewsToBeModifiedVector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_transformInfoInterface (JR/invoke @l_allViewsToBeModifiedVector :jm_get_1 @l_index))
                (vreset! l_viewNameOfViewToBeModified (JR/invoke @l_transformInfoInterface :jm_getName_0))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " is modifying view: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_viewNameOfViewToBeModified)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "insert()")))
                (vreset! l_httpTransformInfoInterface (JR/invoke this :jm_getTransformInfoInterface_0))
                (vreset! l_specifiedTransformInfoInterface (JR/invoke @l_transformInfoEntityInterface :jm_get_3 @l_viewNameOfViewToBeModified (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " is adding data to view: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_viewNameOfViewToBeModified)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "insert()")))
                (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
                (vreset! l_title (JR/invoke (JR/invoke @l_specifiedTransformInfoInterface :jm_getName_0) :jm_substring_1 (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0) :jm_length_0)))
                (if (== (JR/invoke @l_title :jm_compareTo_1 "index") 0)
                    (do
                    (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :TEXT) (str (JR/s (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0)) (JR/s " - Home Page"))))
                    (do
                    (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :TEXT) (str (JR/s (str (JR/s (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0)) (JR/s " -"))) (JR/s @l_title)))))
                (vreset! l_pageValidation (PageValidation/jnew_1 @l_hashMap))
                (if (JR/eq (JR/invoke @l_pageValidation :jm_isValid_0) false)
                    (do
                    (vreset! l_isValid false)))
                (if (JR/eq @l_isValid true)
                    (do
                    (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
                    (JR/invoke @l_document :jm_appendChild_1 (JR/invoke @l_pageValidation :jm_toXmlNode_1 @l_document))
                    (vreset! l_documentString (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                        (do
                        (vreset! l_stringBuffer (StringMaker/jnew_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 @l_viewNameOfViewToBeModified)
                        (JR/invoke @l_stringBuffer :jm_append_1 " is changing data in ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke @l_specifiedTransformInfoInterface :jm_getDataFilePath_0)))
                        (JR/invoke @l_stringBuffer :jm_append_1 " to the following data:\n")
                        (JR/invoke @l_stringBuffer :jm_append_1 @l_documentString)
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                    (JR/invoke (JR/scall 'CustomizerUtil :jm_getInstance_0) :jm_write_2 @l_specifiedTransformInfoInterface @l_documentString)))))
            (JR/jreturn @l_isValid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_transformInfoEntityInterface (volatile! nil) l_objectConfig (volatile! nil) l_httpTransformInfoInterface (volatile! nil) l_allViewsToBeModifiedVector (volatile! nil) l_size (volatile! nil) l_transformInfoInterface (volatile! nil) l_viewNameOfViewToBeModified (volatile! nil) l_specifiedTransformInfoInterface (volatile! nil) l_hashMap (volatile! nil) l_title (volatile! nil) l_pageValidation (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_transformInfoEntityInterface (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
            (vreset! l_objectConfig (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getObjectConfigInterface_0))
            (vreset! l_httpTransformInfoInterface (JR/invoke this :jm_getTransformInfoInterface_0))
            (vreset! l_allViewsToBeModifiedVector (JR/invoke @l_objectConfig :jm_getGroupTransforms_0))
            (vreset! l_size (JR/invoke @l_allViewsToBeModifiedVector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_transformInfoInterface (JR/invoke @l_allViewsToBeModifiedVector :jm_get_1 @l_index))
                (vreset! l_viewNameOfViewToBeModified (JR/invoke @l_transformInfoInterface :jm_getName_0))
                (vreset! l_specifiedTransformInfoInterface (JR/invoke @l_transformInfoEntityInterface :jm_get_3 @l_viewNameOfViewToBeModified (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0)))
                (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
                (vreset! l_title (JR/invoke (JR/invoke @l_specifiedTransformInfoInterface :jm_getName_0) :jm_substring_1 (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0) :jm_length_0)))
                (if (== (JR/invoke @l_title :jm_compareTo_1 "index") 0)
                    (do
                    (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :TEXT) (str (JR/s (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0)) (JR/s " - Home Page"))))
                    (do
                    (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :TEXT) (str (JR/s (str (JR/s (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0)) (JR/s " -"))) (JR/s @l_title)))))
                (vreset! l_pageValidation (PageValidation/jnew_1 @l_hashMap))
                (if (JR/eq (JR/invoke @l_pageValidation :jm_isValid_0) false)
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s "TransformInfo Name for PageValidation:") (JR/s (JR/invoke @l_specifiedTransformInfoInterface :jm_getName_0))))
                    (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s "PageValidation:") (JR/s @l_hashMap)))
                    (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s "PageValidation Info:") (JR/s (JR/invoke @l_pageValidation :jm_validationInfo_0))))))))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "An auto generated page name was invalid.")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'PageValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'PageView this :jm_getTransformInfoInterface_0)))



