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
;; package org.allbinary.logic.visual.transform.info.objectConfig

(ns TransformInfoObjectConfig (:require-macros [JR]))

(JR/register 'TransformInfoObjectConfig nil '[TransformInfoObjectConfigInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :ownerTransformInfoInterface nil)
  (JR/fdefault this :document nil)
  (JR/fdefault this :outputTypeName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_stringBuffer (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :ownerTransformInfoInterface @l_transformInfoInterface)
        (JR/invoke this :jm_createDocument_0)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "TransformInfo: ")
            (if (some? (JR/fget this :ownerTransformInfoInterface))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :ownerTransformInfoInterface) :jm_getName_0)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "No Owner!?#@")))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nConstructed with document: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of this))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "Constructor(TransformInfoInterface)"))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'TransformInfoObjectConfig)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jinit_2 [this p_transformInfoInterface p_document]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_document (volatile! p_document) l_node (volatile! nil) l_stringBuffer (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :ownerTransformInfoInterface @l_transformInfoInterface)
        (JR/fset this :document @l_document)
        (vreset! l_node (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/fget (JR/scall 'OutputTypeData :jm_getInstance_0) :NAME) (JR/invoke (JR/invoke this :jm_getRootNode_0) :jm_getChildNodes_0)))
        (if (some? @l_node)
            (do
            (JR/invoke this :jm_setOutputTypeName_1 (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_node))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "TransformInfo: ")
            (if (some? (JR/fget this :ownerTransformInfoInterface))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :ownerTransformInfoInterface) :jm_getName_0)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "No Owner!?#@")))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nConstructed with document: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of this))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "Constructor(TransformInfoInterface, Document)"))))
  this)

(defn jnew_2 [p_transformInfoInterface p_document ]
  (let [o (JR/alloc 'TransformInfoObjectConfig)] (jinit_2 o p_transformInfoInterface p_document) o))

    
(defn jinit_3 [this p_transformInfoInterface p_name p_type]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_name (volatile! p_name) l_type (volatile! p_type) l_configNameAttr (volatile! nil) l_objectConfigNode (volatile! nil) l_stringBuffer (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :ownerTransformInfoInterface @l_transformInfoInterface)
        (JR/invoke this :jm_createDocument_0)
        (vreset! l_configNameAttr (JR/invoke (JR/fget this :document) :jm_createAttribute_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)))
        (JR/invoke @l_configNameAttr :jm_setValue_1 @l_name)
        (vreset! l_objectConfigNode (JR/invoke (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)) :jm_item_1 0))
        (JR/invoke @l_objectConfigNode :jm_appendChild_1 @l_configNameAttr)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "TransformInfo: ")
            (if (some? (JR/fget this :ownerTransformInfoInterface))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :ownerTransformInfoInterface) :jm_getName_0)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "No Owner!?#@")))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nConstructed with document: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of this))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "Constructor(TransformInfoInterface, name, type)"))))
  this)

(defn jnew_3 [p_transformInfoInterface p_name p_type ]
  (let [o (JR/alloc 'TransformInfoObjectConfig)] (jinit_3 o p_transformInfoInterface p_name p_type) o))

    
(defn jm_createDocument_0 [this]
  (let [ l_objectConfigNode (volatile! nil)]
        (JR/fset this :document (JR/scall 'DomDocumentHelper :jm_create_0))
        (vreset! l_objectConfigNode (JR/invoke (JR/fget this :document) :jm_createElement_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)))
        (JR/invoke (JR/fget this :document) :jm_appendChild_1 @l_objectConfigNode)))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/fget this :ownerTransformInfoInterface)))

    
(defn jm_toXmlDoc_0 [this]
  (let []
        (JR/fget this :document)))

    
(defn jm_setDocument_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/fset this :document @l_document)))
(JR/signature 'TransformInfoObjectConfig :jm_setDocument_1 "Lorg/w3c/dom/Document;" 'jm_setDocument_1)

    
(defn jm_containsView_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_objectConfigNode (volatile! nil) l_viewNodeList (volatile! nil) l_numberOfViews (volatile! nil) l_viewNode (volatile! nil) l_viewAttributes (volatile! nil) l_attrNode (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_objectConfigNode (JR/invoke (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)) :jm_item_1 0))
        (vreset! l_viewNodeList (JR/invoke @l_objectConfigNode :jm_getChildNodes_0))
        (vreset! l_numberOfViews (JR/invoke @l_viewNodeList :jm_getLength_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfViews) (do (JR/vinc l_index 1 :int false))
            (vreset! l_viewNode (JR/invoke @l_viewNodeList :jm_item_1 @l_index))
            (vreset! l_viewAttributes (JR/invoke @l_viewNode :jm_getAttributes_0))
            (vreset! l_attrNode (JR/invoke @l_viewAttributes :jm_getNamedItem_1 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME)))
            (if (== (JR/invoke (JR/invoke @l_transformInfoInterface :jm_getName_0) :jm_compareTo_1 (JR/invoke @l_attrNode :jm_getValue_0)) 0)
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'TransformInfoObjectConfig :jm_containsView_1 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_containsView_1)

    
(defn jm_getTemplateAttributes_0 [this]
  (let [ l_componentNode (volatile! nil)]
        (vreset! l_componentNode (JR/invoke (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)) :jm_item_1 0))
        (JR/invoke @l_componentNode :jm_getAttributes_0)))

    
(defn jm_getName_0 [this]
  (let [ l_attrNode (volatile! nil)]
        (vreset! l_attrNode (JR/invoke (JR/invoke this :jm_getTemplateAttributes_0) :jm_getNamedItem_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)))
        (JR/invoke @l_attrNode :jm_getValue_0)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name) l_attrNode (volatile! nil)]
        (vreset! l_attrNode (JR/invoke (JR/invoke this :jm_getTemplateAttributes_0) :jm_getNamedItem_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)))
        (JR/invoke @l_attrNode :jm_setValue_1 @l_name)))
(JR/signature 'TransformInfoObjectConfig :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_getNodeVector_1 [this p_nodeName]
  (let [ l_nodeName (volatile! p_nodeName) l_componentsNodeList (volatile! nil) l_viewNodeVector (volatile! nil) l_numberOfViews (volatile! nil) l_stringBuffer (volatile! nil)](JR/method
        (vreset! l_componentsNodeList (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 @l_nodeName))
        (if (and (some? @l_componentsNodeList) (> (JR/invoke @l_componentsNodeList :jm_getLength_0) 0))
            (do
            (vreset! l_viewNodeVector (JR/scall 'DomSearchHelper :jm_getAllNodes_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME) (JR/invoke (JR/invoke @l_componentsNodeList :jm_item_1 0) :jm_getChildNodes_0)))
            (vreset! l_numberOfViews (JR/invoke @l_viewNodeVector :jm_size_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Number Of ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_nodeName)
                (JR/invoke @l_stringBuffer :jm_append_1 " Nodes: ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 @l_numberOfViews)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "getNodeVector(nodename)")))
            (JR/jreturn @l_viewNodeVector)))
        (BasicArrayListD/jnew_0))))
(JR/signature 'TransformInfoObjectConfig :jm_getNodeVector_1 "Ljava/lang/String;" 'jm_getNodeVector_1)

    
(defn jm_getTransformDomNodes_1 [this p_nodeName]
  (let [ l_nodeName (volatile! p_nodeName) l_viewVector (volatile! nil) l_viewNodeVector (volatile! nil) l_size (volatile! nil) l_viewNode (volatile! nil) l_index (volatile! nil)]
        (vreset! l_viewVector (BasicArrayListD/jnew_0))
        (vreset! l_viewNodeVector (JR/invoke this :jm_getNodeVector_1 @l_nodeName))
        (vreset! l_size (JR/invoke @l_viewNodeVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_viewNode (JR/invoke @l_viewNodeVector :jm_get_1 @l_index))
            (JR/invoke @l_viewVector :jm_add_1 (TransformInfoDomNode/jnew_1 @l_viewNode))))
        @l_viewVector))
(JR/signature 'TransformInfoObjectConfig :jm_getTransformDomNodes_1 "Ljava/lang/String;" 'jm_getTransformDomNodes_1)

    
(defn jm_getTransforms_1 [this p_nodeName]
  (let [ l_nodeName (volatile! p_nodeName) l_viewVector (volatile! nil) l_viewNodeVector (volatile! nil) l_size (volatile! nil) l_viewNode (volatile! nil) l_index (volatile! nil)]
        (vreset! l_viewVector (BasicArrayListD/jnew_0))
        (vreset! l_viewNodeVector (JR/invoke this :jm_getNodeVector_1 @l_nodeName))
        (vreset! l_size (JR/invoke @l_viewNodeVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_viewNode (JR/invoke @l_viewNodeVector :jm_get_1 @l_index))
            (JR/invoke @l_viewVector :jm_add_1 (JR/invoke (TransformInfoDomNode/jnew_1 @l_viewNode) :jm_getTransformInfoInterface_0))))
        @l_viewVector))
(JR/signature 'TransformInfoObjectConfig :jm_getTransforms_1 "Ljava/lang/String;" 'jm_getTransforms_1)

    
(defn jm_getTransformsGroup_1 [this p_group]
  (let [ l_group (volatile! p_group) l_viewVector (volatile! nil) l_GROUP (volatile! nil) l_componentsNodeList (volatile! nil) l_componentsNode (volatile! nil) l_length (volatile! nil) l_node (volatile! nil) l_attributes (volatile! nil) l_attrNode (volatile! nil) l_value (volatile! nil) l_index (volatile! nil) l_viewNodeVector (volatile! nil) l_numberOfViews (volatile! nil) l_size (volatile! nil) l_viewNode (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Started: ") (JR/s @l_group)) this "getTransformsGroup()")))
        (vreset! l_viewVector (BasicArrayListD/jnew_0))
        (vreset! l_GROUP (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :GROUP))
        (vreset! l_componentsNodeList (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 @l_GROUP))
        (if (and (some? @l_componentsNodeList) (> (JR/invoke @l_componentsNodeList :jm_getLength_0) 0))
            (do
            (vreset! l_componentsNode (JR/invoke @l_componentsNodeList :jm_item_1 0))
            (vreset! l_length (JR/invoke @l_componentsNodeList :jm_getLength_0))
            (do (vreset! l_index 0)
                (JR/jfor true false (< @l_index @l_length) (do (JR/vinc l_index 1 :int false))
                (vreset! l_node (JR/invoke @l_componentsNodeList :jm_item_1 @l_index))
                (vreset! l_attributes (JR/invoke @l_node :jm_getAttributes_0))
                (vreset! l_attrNode (JR/invoke @l_attributes :jm_getNamedItem_1 @l_GROUP))
                (vreset! l_value (JR/invoke @l_attrNode :jm_getValue_0))
                (if (== (JR/invoke @l_value :jm_compareTo_1 @l_group) 0)
                    (do
                    (vreset! l_componentsNode @l_node)
                    (JR/jbreak)))))
            (vreset! l_viewNodeVector (JR/scall 'DomSearchHelper :jm_getAllNodes_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME) (JR/invoke @l_componentsNode :jm_getChildNodes_0)))
            (vreset! l_numberOfViews (JR/invoke @l_viewNodeVector :jm_size_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Nodes: ") (JR/s @l_numberOfViews)) this "getTransformsGroup()")))
            (vreset! l_size (JR/invoke @l_viewNodeVector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_viewNode (JR/invoke @l_viewNodeVector :jm_get_1 @l_index))
                (JR/invoke @l_viewVector :jm_add_1 (TransformInfoDomNode/jnew_1 @l_viewNode)))))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (if (nil? @l_componentsNodeList)
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Number Of Nodes: NULL" this "getTransformsGroup()"))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Number Of Nodes: 0" this "getTransformsGroup()")))))))
        @l_viewVector))
(JR/signature 'TransformInfoObjectConfig :jm_getTransformsGroup_1 "Ljava/lang/String;" 'jm_getTransformsGroup_1)

    
(defn jm_getTransformDomNodes_0 [this]
  (let []
        (JR/invoke this :jm_getTransformDomNodes_1 (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :GROUP))))

    
(defn jm_getTransforms_0 [this]
  (let []
        (JR/invoke this :jm_getTransforms_1 (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :NAME))))

    
(defn jm_getGroupTransforms_0 [this]
  (let []
        (JR/invoke this :jm_getTransforms_1 (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :GROUP))))

    
(defn jm_getParentTransforms_0 [this]
  (let []
        (JR/invoke this :jm_getTransforms_1 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :PARENT))))

    
(defn jm_getRootNode_0 [this]
  (let []
        (JR/invoke (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)) :jm_item_1 0)))

    
(defn jm_setOutputTypeName_1 [this p_outputTypeName]
  (let [ l_outputTypeName (volatile! p_outputTypeName)]
        (JR/fset this :outputTypeName @l_outputTypeName)))
(JR/signature 'TransformInfoObjectConfig :jm_setOutputTypeName_1 "Ljava/lang/String;" 'jm_setOutputTypeName_1)

    
(defn jm_getOutputTypeName_0 [this]
  (let []
        (JR/fget this :outputTypeName)))

    
(defn jm_getInputOutputTypeName_0 [this]
  (let [ l_node (volatile! nil)]
        (vreset! l_node (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :NAME) (JR/invoke (JR/invoke this :jm_getRootNode_0) :jm_getChildNodes_0)))
        (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_node)))

    
(defn jm_getInputOutputTypeFile_0 [this]
  (let [ l_node (volatile! nil)]
        (vreset! l_node (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :FILE) (JR/invoke (JR/invoke this :jm_getRootNode_0) :jm_getChildNodes_0)))
        (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_node)))

    
(defn jm_getImportUriPath_0 [this]
  (let [ l_node (volatile! nil)]
        (vreset! l_node (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'XslData :jm_getInstance_0) :ROOT_IMPORT_URI) (JR/invoke (JR/invoke this :jm_getRootNode_0) :jm_getChildNodes_0)))
        (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_node)))

    
(defn jm_toString_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (some? (JR/fget this :document))
                (do
                (JR/jreturn (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/fget this :document))))
                (do
                (JR/jreturn nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "DOM Document error" this (JR/fget (JR/fget this :commonStrings) :TOSTRING))))
            (JR/jreturn nil)) :else (throw jt))))))))



