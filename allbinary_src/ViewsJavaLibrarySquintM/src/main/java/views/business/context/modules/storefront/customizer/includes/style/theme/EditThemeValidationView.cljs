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
;; package views.business.context.modules.storefront.customizer.includes.style.theme

(ns EditThemeValidationView (:require-macros [JR]))

(JR/register 'EditThemeValidationView 'ThemeCustomizerView '[ValidationComponentInterface])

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
        (ThemeCustomizerView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'EditThemeValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_isValid (volatile! nil) l_categoryFactoryInterface (volatile! nil) l_categoryLoaderInterface (volatile! nil) l_rootStoreThemeCategoryInterface (volatile! nil) l_storeThemeCategoryInterface (volatile! nil) l_domNodeInterface (volatile! nil) l_document (volatile! nil) l_documentString (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_isValid true)
            (vreset! l_categoryFactoryInterface (StoreThemeCategoryFactory/jnew_1 (JR/invoke this :jm_getTransformInfoInterface_0)))
            (vreset! l_categoryLoaderInterface (JR/scall 'CategoryLoaderFactory :jm_getInstance_1 @l_categoryFactoryInterface))
            (vreset! l_rootStoreThemeCategoryInterface (JR/invoke @l_categoryFactoryInterface :jm_getRootInstance_0))
            (vreset! l_storeThemeCategoryInterface (JR/invoke @l_categoryLoaderInterface :jm_getAll_1 @l_rootStoreThemeCategoryInterface))
            (JR/fset this :validationInterface (StoreThemeCategoryPathValidationView/jnew_1 @l_storeThemeCategoryInterface))
            (vreset! l_isValid (JR/invoke (JR/fget this :validationInterface) :jm_isValid_0))
            (vreset! l_domNodeInterface (JR/fget this :validationInterface))
            (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
            (JR/invoke @l_document :jm_appendChild_1 (JR/invoke @l_domNodeInterface :jm_toXmlNode_1 @l_document))
            (vreset! l_documentString (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Setting Data: ") (JR/s @l_documentString)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
            (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_setData_1 @l_documentString)
            (JR/jreturn @l_isValid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :validationInterface) :jm_validationInfo_0))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Getting Validation Info")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'EditThemeValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'ThemeCustomizerView this :jm_getTransformInfoInterface_0)))



