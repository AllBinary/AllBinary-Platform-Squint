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
;; package views.business.context.modules.storefront.customizer

(ns CustomizerUtil (:require-macros [JR]))

(JR/register 'CustomizerUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (CustomizerUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CustomizerUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CustomizerUtil)] (jinit_0 o) o))

    
(defn jm_getTransformInfoInterfaceToCustomize_2 [this p_customizerTransformInfoInterface p_transformInfoInterface]
  (let [ l_customizerTransformInfoInterface (volatile! p_customizerTransformInfoInterface) l_transformInfoInterface (volatile! p_transformInfoInterface) l_transformInfoEntityInterface (volatile! nil) l_viewName (volatile! nil) l_httpTransformInfoInterface (volatile! nil) l_customizedTransformInfoInterface (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_customizerTransformInfoInterface :jm_getName_0))) this "getTransformInfoInterfaceToCustomize()")))
        (vreset! l_transformInfoEntityInterface (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
        (vreset! l_viewName (JR/invoke @l_transformInfoInterface :jm_getName_0))
        (vreset! l_httpTransformInfoInterface @l_customizerTransformInfoInterface)
        (vreset! l_customizedTransformInfoInterface (JR/invoke @l_transformInfoEntityInterface :jm_get_3 @l_viewName (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0)))
        @l_customizedTransformInfoInterface))
(JR/signature 'CustomizerUtil :jm_getTransformInfoInterfaceToCustomize_2 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getTransformInfoInterfaceToCustomize_2)

    
(defn jm_getTransformInfoObjectConfigComponentNodesToCustomize_2 [this p_customizerTransformInfoInterface p_transformInfoInterface]
  (let [ l_customizerTransformInfoInterface (volatile! p_customizerTransformInfoInterface) l_transformInfoInterface (volatile! p_transformInfoInterface) l_transformInfoEntityInterface (volatile! nil) l_viewName (volatile! nil) l_httpTransformInfoInterface (volatile! nil) l_customizedTransformInfoInterface (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_customizerTransformInfoInterface :jm_getName_0))) this "getTransformInfoObjectConfigComponentNodesToCustomize()")))
        (vreset! l_transformInfoEntityInterface (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
        (vreset! l_viewName (JR/invoke @l_transformInfoInterface :jm_getName_0))
        (vreset! l_httpTransformInfoInterface @l_customizerTransformInfoInterface)
        (vreset! l_customizedTransformInfoInterface (JR/invoke @l_transformInfoEntityInterface :jm_get_3 @l_viewName (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0)))
        (JR/invoke this :jm_getTransformInfoObjectConfigComponentNodes_1 @l_customizedTransformInfoInterface)))
(JR/signature 'CustomizerUtil :jm_getTransformInfoObjectConfigComponentNodesToCustomize_2 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getTransformInfoObjectConfigComponentNodesToCustomize_2)

    
(defn jm_getTransformInfoObjectConfigComponentNodes_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_transformInfoObjectConfigInterface (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "getTransformInfoObjectConfigComponentNodes()")))
        (vreset! l_transformInfoObjectConfigInterface (JR/invoke @l_transformInfoInterface :jm_getObjectConfigInterface_0))
        (JR/invoke @l_transformInfoObjectConfigInterface :jm_getTransforms_0)))
(JR/signature 'CustomizerUtil :jm_getTransformInfoObjectConfigComponentNodes_1 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getTransformInfoObjectConfigComponentNodes_1)

    
(defn jm_getTransformInfoObjectConfigGroupComponentNodes_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_transformInfoObjectConfigInterface (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "getTransformInfoObjectConfigComponentNodes()")))
        (vreset! l_transformInfoObjectConfigInterface (JR/invoke @l_transformInfoInterface :jm_getObjectConfigInterface_0))
        (JR/invoke @l_transformInfoObjectConfigInterface :jm_getGroupTransforms_0)))
(JR/signature 'CustomizerUtil :jm_getTransformInfoObjectConfigGroupComponentNodes_1 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getTransformInfoObjectConfigGroupComponentNodes_1)

    
(defn jm_insert_2 [this p_transformInfoInterface p_domNodeInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_domNodeInterface (volatile! p_domNodeInterface) l_transformInfoEntityInterface (volatile! nil) l_allViewsToBeModified (volatile! nil) l_document (volatile! nil) l_documentString (volatile! nil) l_stringBuffer (volatile! nil) l_size (volatile! nil) l_transformInfo (volatile! nil) l_viewNameOfViewToBeModified (volatile! nil) l_httpTransformInfoInterface (volatile! nil) l_specifiedTransformInfoInterface (volatile! nil) l_index (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "insert()")))
        (vreset! l_transformInfoEntityInterface (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
        (vreset! l_allViewsToBeModified (JR/invoke this :jm_getTransformInfoObjectConfigGroupComponentNodes_1 @l_transformInfoInterface))
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
        (JR/invoke @l_document :jm_appendChild_1 (JR/invoke @l_domNodeInterface :jm_toXmlNode_1 @l_document))
        (vreset! l_documentString (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "Total Views For Modification: ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_allViewsToBeModified :jm_size_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " New Xml/Data: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_documentString)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "insert()")))
        (JR/invoke @l_transformInfoInterface :jm_setData_1 @l_documentString)
        (vreset! l_size (JR/invoke @l_allViewsToBeModified :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_transformInfo (JR/invoke @l_allViewsToBeModified :jm_get_1 @l_index))
            (vreset! l_viewNameOfViewToBeModified (JR/invoke @l_transformInfo :jm_getName_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_transformInfoInterface :jm_getName_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " is modifying view: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_viewNameOfViewToBeModified)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "insert()")))
            (vreset! l_httpTransformInfoInterface @l_transformInfoInterface)
            (vreset! l_specifiedTransformInfoInterface (JR/invoke @l_transformInfoEntityInterface :jm_get_3 @l_viewNameOfViewToBeModified (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0)))
            (if (nil? @l_specifiedTransformInfoInterface)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_transformInfoInterface :jm_getName_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " is unable to add data to view: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_viewNameOfViewToBeModified)
                    (JR/invoke @l_stringBuffer :jm_append_1 " since it does not exist")
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "insert()"))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0)) (JR/s " is adding data to view: "))) (JR/s @l_viewNameOfViewToBeModified)) this "insert()")))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_viewNameOfViewToBeModified)
                    (JR/invoke @l_stringBuffer :jm_append_1 " is changing data in ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke @l_specifiedTransformInfoInterface :jm_getDataFilePath_0)))
                    (JR/invoke @l_stringBuffer :jm_append_1 " to the following data:\n")
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_documentString)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "insert()")))
                (JR/invoke this :jm_write_2 @l_specifiedTransformInfoInterface @l_documentString)))))))
(JR/signature 'CustomizerUtil :jm_insert_2 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/data/tree/dom/DomNodeInterface;" 'jm_insert_2)

    
(defn jm_write_2 [this p_specifiedTransformInfoInterface p_documentString]
  (let [ l_specifiedTransformInfoInterface (volatile! p_specifiedTransformInfoInterface) l_documentString (volatile! p_documentString) l_transformInfoEntityInterface (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_specifiedTransformInfoInterface :jm_getName_0))) this "write()")))
        (vreset! l_transformInfoEntityInterface (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
        (JR/invoke @l_specifiedTransformInfoInterface :jm_setData_1 @l_documentString)
        (JR/invoke @l_transformInfoEntityInterface :jm_update_1 (JR/invoke @l_specifiedTransformInfoInterface :jm_toHashMap_0))))
(JR/signature 'CustomizerUtil :jm_write_2 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Ljava/lang/String;" 'jm_write_2)

    
(defn jm_getViewDataForComponentsInObjectConfig_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_transformInfoObjectConfigInterface (volatile! nil) l_allViewsToBeModified (volatile! nil) l_transformInfoEntityInterface (volatile! nil) l_size (volatile! nil) l_nextTransformInfoInterface (volatile! nil) l_viewNameOfViewToBeModified (volatile! nil) l_httpTransformInfoInterface (volatile! nil) l_specifiedTransformInfoInterface (volatile! nil) l_index (volatile! nil)](JR/method
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "getViewDataForComponentsInObjectConfig()")))
        (vreset! l_transformInfoObjectConfigInterface (JR/invoke @l_transformInfoInterface :jm_getObjectConfigInterface_0))
        (vreset! l_allViewsToBeModified (JR/invoke @l_transformInfoObjectConfigInterface :jm_getGroupTransforms_0))
        (vreset! l_transformInfoEntityInterface (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
        (vreset! l_size (JR/invoke @l_allViewsToBeModified :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextTransformInfoInterface (JR/invoke @l_allViewsToBeModified :jm_get_1 @l_index))
            (vreset! l_viewNameOfViewToBeModified (JR/invoke @l_nextTransformInfoInterface :jm_getName_0))
            (vreset! l_httpTransformInfoInterface @l_transformInfoInterface)
            (vreset! l_specifiedTransformInfoInterface (JR/invoke @l_transformInfoEntityInterface :jm_get_3 @l_viewNameOfViewToBeModified (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0)))
            (JR/jreturn (JR/invoke @l_specifiedTransformInfoInterface :jm_getDataDocument_0))))
        (JR/jthrow (JR/jvm-new java.lang.Exception "No Components Specified in ObjectConfig")))))
(JR/signature 'CustomizerUtil :jm_getViewDataForComponentsInObjectConfig_1 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getViewDataForComponentsInObjectConfig_1)



