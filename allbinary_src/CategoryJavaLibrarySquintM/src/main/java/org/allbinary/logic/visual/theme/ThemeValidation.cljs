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
;; package org.allbinary.logic.visual.theme

(ns ThemeValidation (:require-macros [JR]))

(JR/register 'ThemeValidation nil '[ThemeInterface ValidationInterface DomNodeInterface CompositeTransformInfoInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :transformInfoInterface nil)
  (JR/fdefault this :styleValidationInterface nil)
  (JR/fdefault this :themeName nil)
  (JR/fdefault this :themePreviewImageName nil)
  (JR/fdefault this :webAppAbPath nil)
  (JR/fdefault this :categoryAbPath nil)
  (JR/fdefault this :fileAbPath nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_transformInfoInterface p_cssStyleValidation p_categoryThemePath]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_cssStyleValidation (volatile! p_cssStyleValidation) l_categoryThemePath (volatile! p_categoryThemePath) l_pathData (volatile! nil) l_pathUtil (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (vreset! l_pathData (JR/scall 'AbPathData :jm_getInstance_0))
        (vreset! l_pathUtil (JR/scall 'PathUtil :jm_getInstance_0))
        (JR/fset this :categoryAbPath (JR/invoke @l_pathUtil :jm_removeNameFromPath_1 @l_categoryThemePath))
        (JR/fset this :themeName (JR/invoke @l_pathData :jm_getNameFromPath_1 @l_categoryThemePath))
        (JR/fset this :styleValidationInterface @l_cssStyleValidation)
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_3 [p_transformInfoInterface p_cssStyleValidation p_categoryThemePath ]
  (let [o (JR/alloc 'ThemeValidation)] (jinit_3 o p_transformInfoInterface p_cssStyleValidation p_categoryThemePath) o))

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_ [this p_transformInfoInterface p_hashMap]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_hashMap (volatile! p_hashMap) l_categoryThemeAbPath (volatile! nil) l_pathData (volatile! nil) l_pathUtil (volatile! nil) l_stringBuffer (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (vreset! l_categoryThemeAbPath (AbPath/jnew_2 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'ThemeData :jm_getInstance_0) :PATH)) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (vreset! l_pathData (JR/scall 'AbPathData :jm_getInstance_0))
        (vreset! l_pathUtil (JR/scall 'PathUtil :jm_getInstance_0))
        (JR/fset this :categoryAbPath (JR/invoke @l_pathUtil :jm_removeNameFromPath_1 (JR/to-string-of @l_categoryThemeAbPath)))
        (JR/fset this :themeName (JR/invoke @l_pathData :jm_getNameFromPath_1 (JR/to-string-of @l_categoryThemeAbPath)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "CategoryThemePath: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_categoryThemeAbPath))
            (JR/invoke @l_stringBuffer :jm_append_1 " & CategoryPath: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :categoryAbPath)))
            (JR/invoke @l_stringBuffer :jm_append_1 " & ThemeName: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :themeName))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Http Request Constructor" this (JR/to-string-of @l_stringBuffer))))
        (JR/invoke this :jm_init_0))
  this)

(declare jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_ jinit_2_oLorg_allbinary_business_category_store_theme_StoreThemeCategoryInterface_Lorg_w3c_dom_Node_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Ljava/util/HashMap;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_]["Lorg/allbinary/business/category/store/theme/StoreThemeCategoryInterface;Lorg/w3c/dom/Node;" jinit_2_oLorg_allbinary_business_category_store_theme_StoreThemeCategoryInterface_Lorg_w3c_dom_Node_]] (rest jargs) jargs))

(defn jnew_2 [p_transformInfoInterface p_hashMap ]
  (let [o (JR/alloc 'ThemeValidation)] (jinit_2 o p_transformInfoInterface p_hashMap) o))

    
(defn jinit_2_oLorg_allbinary_business_category_store_theme_StoreThemeCategoryInterface_Lorg_w3c_dom_Node_ [this p_storeThemeCategoryInterface p_node]
  (let [ l_storeThemeCategoryInterface (volatile! p_storeThemeCategoryInterface) l_node (volatile! p_node) l_themeNameNode (volatile! nil) l_valueNode (volatile! nil) l_previewImageNameNode (volatile! nil) l_previewImageNameValueNode (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface (JR/invoke @l_storeThemeCategoryInterface :jm_getTransformInfoInterface_0))
        (JR/fset this :categoryAbPath (JR/invoke @l_storeThemeCategoryInterface :jm_getPath_0))
        (vreset! l_themeNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'ThemeData :jm_getInstance_0) :NAME) (JR/invoke @l_node :jm_getChildNodes_0)))
        (vreset! l_valueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DomData "VALUE") (JR/invoke @l_themeNameNode :jm_getChildNodes_0)))
        (JR/fset this :themeName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_valueNode))
        (vreset! l_previewImageNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'ThemeData :jm_getInstance_0) :PREVIEW_IMAGE_NAME) (JR/invoke @l_node :jm_getChildNodes_0)))
        (vreset! l_previewImageNameValueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DomData "VALUE") (JR/invoke @l_previewImageNameNode :jm_getChildNodes_0)))
        (JR/fset this :themePreviewImageName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_previewImageNameValueNode))
        (JR/fset this :webAppAbPath (JR/invoke @l_storeThemeCategoryInterface :jm_getWebAppPath_0))
        (JR/invoke this :jm_init_1 @l_storeThemeCategoryInterface))
  this)

    
(defn jm_init_0 [this]
  (let [ l_categoryFactoryInterface (volatile! nil) l_categoryLoaderInterface (volatile! nil) l_rootStoreThemeCategoryInterface (volatile! nil)]
        (vreset! l_categoryFactoryInterface (StoreThemeCategoryFactory/jnew_1 (JR/invoke this :jm_getTransformInfoInterface_0)))
        (vreset! l_categoryLoaderInterface (JR/scall 'CategoryLoaderFactory :jm_getInstance_1 @l_categoryFactoryInterface))
        (vreset! l_rootStoreThemeCategoryInterface (JR/invoke @l_categoryFactoryInterface :jm_getRootInstance_0))
        (JR/invoke this :jm_init_1 @l_rootStoreThemeCategoryInterface)))

    
(defn jm_init_1 [this p_storeThemeCategoryInterface]
  (let [ l_storeThemeCategoryInterface (volatile! p_storeThemeCategoryInterface)]
        (JR/fset this :fileAbPath (AbPath/jnew_2 (str (JR/s (JR/to-string-of (JR/invoke @l_storeThemeCategoryInterface :jm_getRootFilePath_0))) (JR/s (JR/to-string-of (JR/fget this :categoryAbPath)))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/fset this :webAppAbPath (JR/invoke @l_storeThemeCategoryInterface :jm_getWebAppPath_0))))
(JR/signature 'ThemeValidation :jm_init_1 "Lorg/allbinary/business/category/store/theme/StoreThemeCategoryInterface;" 'jm_init_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/fget this :transformInfoInterface)))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :themeName)))

    
(defn jm_getPreviewImageName_0 [this]
  (let []
        (JR/fget this :themePreviewImageName)))

    
(defn jm_getPreviewImagePath_0 [this]
  (let []
        (str (JR/s (JR/to-string-of (JR/fget this :webAppAbPath))) (JR/s (JR/to-string-of (JR/fget this :categoryAbPath))))))

    
(defn jm_getPath_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :categoryAbPath))))

    
(defn jm_getCssStyleValidation_0 [this]
  (let [ l_cssStyleFileAbPath (volatile! nil) l_cryptFileReader (volatile! nil) l_document (volatile! nil)]
        (if (nil? (JR/fget this :styleValidationInterface))
            (do
            (vreset! l_cssStyleFileAbPath (AbPath/jnew_2 (JR/to-string-of (JR/fget this :fileAbPath)) (str (JR/s (str (JR/s (JR/fget this :themeName)) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP)))) (JR/s (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :UNCRYPTED_EXTENSION)))))
            (vreset! l_cryptFileReader (CryptFileReader/jnew_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :ENCRYPTED_EXTENSION)))
            (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 (JR/invoke @l_cryptFileReader :jm_get_1 @l_cssStyleFileAbPath)))
            (JR/fset this :styleValidationInterface (CssStyleValidation/jnew_1 @l_document))))
        (JR/fget this :styleValidationInterface)))

    
(defn jm_isValid_0 [this]
  (let [ l_isValid (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_isValid true)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :categoryAbPath)) (JR/sget 'AbSqlData "MINSTRING") (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (vreset! l_isValid false)))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 (JR/fget this :themeName) (JR/sget 'AbSqlData "MINSTRING") (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (vreset! l_isValid false)))
            (if (not (JR/invoke (JR/invoke (JR/invoke this :jm_getCssStyleValidation_0) :jm_isValid_0) :jm_booleanValue_0))
                (do
                (vreset! l_isValid false)))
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
            (JR/invoke @l_stringBuffer :jm_append_1 "Theme Validation Error")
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
(JR/signature 'ThemeValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke this :jm_getName_0)))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getName_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getPath_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getPreviewImageName_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getPreviewImagePath_0))
        @l_vector))

    
(defn jm_toHashMap_0 [this]
  (let [ l_themeData (volatile! nil) l_hashMap (volatile! nil)]
        (vreset! l_themeData (JR/scall 'ThemeData :jm_getInstance_0))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_themeData :NAME) (JR/invoke this :jm_getName_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_themeData :PATH) (JR/invoke this :jm_getPath_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_themeData :PREVIEW_IMAGE_NAME) (JR/invoke this :jm_getPreviewImageName_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_themeData :PREVIEW_IMAGE_PATH) (JR/invoke this :jm_getPreviewImagePath_0))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_domNodeInterface (volatile! nil)]
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'ThemeData :jm_getInstance_0) :NAME) (JR/invoke this :jm_toHashMap_0)))
        (vreset! l_domNodeInterface (JR/invoke this :jm_getCssStyleValidation_0))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_domNodeInterface :jm_toXmlNode_1 @l_document))
        @l_node))
(JR/signature 'ThemeValidation :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



