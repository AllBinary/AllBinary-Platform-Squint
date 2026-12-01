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
;; package views.business.context.modules.storefront.customizer.template

;;Sets Template Type
(ns InsertCustomizerValidationView (:require-macros [JR]))

(JR/register 'InsertCustomizerValidationView 'HttpStoreComponentView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :viewName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_requestHashMap (volatile! nil)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (vreset! l_requestHashMap (JR/invoke (RequestParams/jnew_1 (JR/invoke this :jm_getPageContext_0)) :jm_toHashMap_0))
        (JR/fset this :viewName (JR/invoke @l_requestHashMap :jm_get_1 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'InsertCustomizerValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_isValid (volatile! nil) l_objectConfig (volatile! nil) l_componentVector (volatile! nil) l_size (volatile! nil) l_stringBuffer (volatile! nil) l_transformInfo (volatile! nil) l_transformInfoName (volatile! nil) l_componentInterface (volatile! nil) l_templateViewObjectConfig (volatile! nil) l_storeName (volatile! nil) l_endIndex (volatile! nil) l_storePrepend (volatile! nil) l_viewNamePostfix (volatile! nil) l_newViewNameStringBuffer (volatile! nil) l_commonSeps (volatile! nil) l_transformInfosData (volatile! nil) l_newViewName (volatile! nil) l_updatedTransformInfoHashMap (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Started Validation" this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (vreset! l_isValid true)
            (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :viewName))
                (do
                (vreset! l_isValid false))
                (do
                (vreset! l_objectConfig (NoTemplateTransformInfoObjectConfig/jnew_2 (JR/invoke this :jm_getTransformInfoInterface_0) (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getObjectConfigInterface_0) :jm_toXmlDoc_0)))
                (vreset! l_componentVector (JR/invoke @l_objectConfig :jm_getGroupTransforms_0))
                (vreset! l_size (JR/invoke @l_componentVector :jm_size_0))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Pointing ")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_componentVector :jm_size_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " Components")
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_transformInfo (JR/invoke @l_componentVector :jm_get_1 @l_index))
                    (vreset! l_transformInfoName (JR/invoke @l_transformInfo :jm_getName_0))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Setting Template Component with ViewName: ") (JR/s @l_transformInfoName)) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                    (vreset! l_componentInterface (JR/invoke (JR/scall 'TransformFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) @l_transformInfoName (JR/invoke this :jm_getTransformInfoInterface_0)))
                    (vreset! l_templateViewObjectConfig (InsertTemplateCustomizerTransformInfoObjectConfig/jnew_2 (JR/invoke @l_componentInterface :jm_getTransformInfoInterface_0) (JR/invoke (JR/invoke (JR/invoke @l_componentInterface :jm_getTransformInfoInterface_0) :jm_getObjectConfigInterface_0) :jm_toXmlDoc_0)))
                    (vreset! l_storeName (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0))
                    (vreset! l_endIndex (int (JR/unchecked-add (JR/invoke (JR/fget this :viewName) :jm_indexOf_1 @l_storeName) (JR/slength @l_storeName))))
                    (vreset! l_storePrepend (JR/invoke (JR/fget this :viewName) :jm_substring_2 0 @l_endIndex))
                    (vreset! l_viewNamePostfix (JR/invoke (JR/fget this :viewName) :jm_substring_2 @l_endIndex (JR/slength (JR/fget this :viewName))))
                    (vreset! l_newViewNameStringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_newViewNameStringBuffer :jm_append_1 @l_storePrepend)
                    (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
                    (vreset! l_transformInfosData (JR/scall 'TransformInfosData :jm_getInstance_0))
                    (if (>= (JR/invoke @l_transformInfoName :jm_indexOf_1 (JR/fget @l_transformInfosData :SMALL_PREVIEW)) 0)
                        (do
                        (JR/invoke @l_newViewNameStringBuffer :jm_append_1 (JR/fget @l_commonSeps :SPACE))
                        (JR/invoke @l_newViewNameStringBuffer :jm_append_1 (JR/fget @l_transformInfosData :SMALL_PREVIEW)))
                        (if (>= (JR/invoke @l_transformInfoName :jm_indexOf_1 (JR/fget @l_transformInfosData :PREVIEW)) 0)
                        (do
                        (JR/invoke @l_newViewNameStringBuffer :jm_append_1 (JR/fget @l_commonSeps :SPACE))
                        (JR/invoke @l_newViewNameStringBuffer :jm_append_1 (JR/fget @l_transformInfosData :PREVIEW)))))
                    (JR/invoke @l_newViewNameStringBuffer :jm_append_1 (JR/fget @l_commonSeps :SPACE))
                    (JR/invoke @l_newViewNameStringBuffer :jm_append_1 @l_viewNamePostfix)
                    (if (>= (JR/invoke @l_transformInfoName :jm_indexOf_1 (JR/sget 'GeneratorTransformInfoData "NAME")) 0)
                        (do
                        (JR/invoke @l_newViewNameStringBuffer :jm_append_1 (JR/fget @l_commonSeps :SPACE))
                        (JR/invoke @l_newViewNameStringBuffer :jm_append_1 (JR/sget 'GeneratorTransformInfoData "NAME"))))
                    (vreset! l_newViewName (JR/to-string-of @l_newViewNameStringBuffer))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                        (do
                        (vreset! l_stringBuffer (StringMaker/jnew_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 "Template Component: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 @l_transformInfoName)
                        (JR/invoke @l_stringBuffer :jm_append_1 "\n Now Pointing To View Name: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 @l_newViewName)
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                    (JR/invoke @l_templateViewObjectConfig :jm_set_1 @l_newViewName)
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                        (do
                        (vreset! l_stringBuffer (StringMaker/jnew_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 "Template Component: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 @l_transformInfoName)
                        (JR/invoke @l_stringBuffer :jm_append_1 "\n with ObjectConfig: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_templateViewObjectConfig))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                    (JR/invoke (JR/invoke @l_componentInterface :jm_getTransformInfoInterface_0) :jm_setObjectConfigInterface_1 @l_templateViewObjectConfig)
                    (vreset! l_updatedTransformInfoHashMap (JR/invoke (JR/invoke @l_componentInterface :jm_getTransformInfoInterface_0) :jm_toHashMap_0))
                    (JR/invoke (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0) :jm_update_1 @l_updatedTransformInfoHashMap)))))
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
            (JR/invoke @l_stringBuffer :jm_append_1 "Error: Template Name Is Empty.")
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
(JR/signature 'InsertCustomizerValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_view_0 [this]
  (let []
        (JR/invoke (JR/scall 'ValidationOnlyTempUtil :jm_getInstance_0) :jm_view_1 this)))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'HttpStoreComponentView this :jm_getTransformInfoInterface_0)))



