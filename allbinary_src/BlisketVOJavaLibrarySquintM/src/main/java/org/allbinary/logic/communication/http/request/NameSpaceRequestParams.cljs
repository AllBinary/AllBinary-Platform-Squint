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
;; package org.allbinary.logic.communication.http.request

;;containing string values and other hashmaps of the like
(ns NameSpaceRequestParams (:require-macros [JR]))

(JR/register 'NameSpaceRequestParams 'RequestParams '[])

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

    
(defn jinit_0 [this]
  (let []
        (RequestParams/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Constructing empty" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'NameSpaceRequestParams)] (jinit_0 o) o))

    
(defn jinit_1_oLjavax_servlet_http_HttpServletRequest_ [this p_httpServletRequest]
  (let [ l_httpServletRequest (volatile! p_httpServletRequest)]
        (RequestParams/jinit_1 this @l_httpServletRequest) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Constructing from HttpServletRequest" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(declare jinit_1_oLjavax_servlet_http_HttpServletRequest_ jinit_1_oLjavax_servlet_jsp_PageContext_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljavax/servlet/http/HttpServletRequest;" jinit_1_oLjavax_servlet_http_HttpServletRequest_]["Ljavax/servlet/jsp/PageContext;" jinit_1_oLjavax_servlet_jsp_PageContext_]] (rest jargs) jargs))

(defn jnew_1 [p_httpServletRequest ]
  (let [o (JR/alloc 'NameSpaceRequestParams)] (jinit_1 o p_httpServletRequest) o))

    
(defn jinit_1_oLjavax_servlet_jsp_PageContext_ [this p_pageContext]
  (let [ l_pageContext (volatile! p_pageContext)]
        (RequestParams/jinit_1 this @l_pageContext) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Constructing from PageContext" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

    
(defn jm_createPackageNode_3 [this p_document p_packageName p_packagePropertiesHashMap]
  (let [ l_document (volatile! p_document) l_packageName (volatile! p_packageName) l_packagePropertiesHashMap (volatile! p_packagePropertiesHashMap) l_node (volatile! nil) l_propertyKeySet (volatile! nil) l_propertyKeySetArray (volatile! nil) l_size (volatile! nil) l_propertyName (volatile! nil) l_propertyValue (volatile! nil) l_propertyNode (volatile! nil) l_index (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 @l_packageName))
        (vreset! l_propertyKeySet (JR/invoke @l_packagePropertiesHashMap :jm_keySet_0))
        (vreset! l_propertyKeySetArray (JR/invoke @l_propertyKeySet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_propertyKeySetArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_propertyName (JR/aget* @l_propertyKeySetArray @l_index))
            (vreset! l_propertyValue (JR/invoke @l_packagePropertiesHashMap :jm_get_1 @l_propertyName))
            (vreset! l_propertyNode (JR/scall 'ModDomHelper :jm_createTextNode_3 @l_document @l_propertyName @l_propertyValue))
            (JR/invoke @l_node :jm_appendChild_1 @l_propertyNode)))
        @l_node))
(JR/signature 'NameSpaceRequestParams :jm_createPackageNode_3 "Lorg/w3c/dom/Document;Ljava/lang/String;Ljava/util/HashMap;" 'jm_createPackageNode_3)

    
(defn jm_createPackageMultiNode_4 [this p_document p_nameSpaceRequestParam p_packageName p_packagePropertiesHashMap]
  (let [ l_document (volatile! p_document) l_nameSpaceRequestParam (volatile! p_nameSpaceRequestParam) l_packageName (volatile! p_packageName) l_packagePropertiesHashMap (volatile! p_packagePropertiesHashMap) l_beginIndex (volatile! nil) l_indexValue (volatile! nil) l_multiElementPackage (volatile! nil) l_selectedValue (volatile! nil) l_propertyValue (volatile! nil) l_nextNode (volatile! nil) l_indexNode (volatile! nil)]
        (vreset! l_beginIndex (JR/invoke @l_packageName :jm_indexOf_1 \[))
        (vreset! l_indexValue (JR/invoke @l_packageName :jm_substring_2 (int (JR/unchecked-add @l_beginIndex 1)) (int (JR/unchecked-subtract (JR/slength @l_packageName) 1))))
        (vreset! l_multiElementPackage (JR/invoke @l_packageName :jm_substring_2 0 @l_beginIndex))
        (vreset! l_selectedValue (JR/invoke @l_nameSpaceRequestParam :jm_getValue_0))
        (vreset! l_propertyValue (JR/invoke @l_packagePropertiesHashMap :jm_get_1 (JR/sget 'DomData "VALUE")))
        (if (not (== (JR/invoke @l_propertyValue :jm_compareTo_1 (JR/sget 'NameSpaceRequestParamData "VALUE")) 0))
            (do
            (vreset! l_selectedValue @l_propertyValue)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "\nAppending Multinode Element: ") (JR/s @l_multiElementPackage))) (JR/s "["))) (JR/s @l_indexValue))) (JR/s "] "))) (JR/s @l_selectedValue)) this "createPackageMultiNode")))
        (vreset! l_nextNode (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document @l_multiElementPackage @l_selectedValue))
        (vreset! l_indexNode (JR/scall 'ModDomHelper :jm_createTextNode_3 @l_document (JR/sget 'DomData "INDEX") @l_indexValue))
        (JR/invoke @l_nextNode :jm_appendChild_1 @l_indexNode)
        @l_nextNode))
(JR/signature 'NameSpaceRequestParams :jm_createPackageMultiNode_4 "Lorg/w3c/dom/Document;Lorg/allbinary/logic/communication/http/request/NameSpaceRequestParam;Ljava/lang/String;Ljava/util/HashMap;" 'jm_createPackageMultiNode_4)

    
(defn jm_getRootNode_3 [this p_rootElementPackage p_packagePropertiesHashMap p_document]
  (let [ l_rootElementPackage (volatile! p_rootElementPackage) l_packagePropertiesHashMap (volatile! p_packagePropertiesHashMap) l_document (volatile! p_document) l_rootNode (volatile! nil) l_node (volatile! nil)]
        (vreset! l_rootNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 @l_rootElementPackage (JR/invoke @l_document :jm_getChildNodes_0)))
        (if (nil? @l_rootNode)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "\nAppending Document Root: ") (JR/s "\nElementName: "))) (JR/s @l_rootElementPackage))) (JR/s "\nProperties: "))) (JR/s (JR/to-string-of @l_packagePropertiesHashMap))) this "getRootNode")))
            (vreset! l_node (JR/invoke this :jm_createPackageNode_3 @l_document @l_rootElementPackage @l_packagePropertiesHashMap))
            (JR/invoke @l_document :jm_appendChild_1 @l_node)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "\nAppended Document Created: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document))) this "getRootNode")))
            @l_node)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "\nUsing Existing Root Node" this "getRootNode")))
            @l_rootNode))))
(JR/signature 'NameSpaceRequestParams :jm_getRootNode_3 "Ljava/lang/String;Ljava/util/HashMap;Lorg/w3c/dom/Document;" 'jm_getRootNode_3)

    
(defn jm_addNewProperties_3 [this p_document p_node p_nextPackagePropertiesHashMap]
  (let [ l_document (volatile! p_document) l_node (volatile! p_node) l_nextPackagePropertiesHashMap (volatile! p_nextPackagePropertiesHashMap) l_propertyNameSet (volatile! nil) l_propertyNameSetArray (volatile! nil) l_size (volatile! nil) l_nextPropertyName (volatile! nil) l_propertyValue (volatile! nil) l_valueNode (volatile! nil) l_newPropertyNode (volatile! nil) l_existingElementNodeTextNodeValue (volatile! nil) l_index (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "\nAdding Any New Properties: ") :jm_append_1 (JR/to-string-of @l_nextPackagePropertiesHashMap)) :jm_append_1 "\nto node: ") :jm_append_1 (JR/invoke @l_node :jm_getNodeName_0))) this "addNewProperties")))
        (vreset! l_propertyNameSet (JR/invoke @l_nextPackagePropertiesHashMap :jm_keySet_0))
        (vreset! l_propertyNameSetArray (JR/invoke @l_propertyNameSet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_propertyNameSetArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextPropertyName (JR/aget* @l_propertyNameSetArray @l_index))
            (vreset! l_propertyValue (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getNonNull_1 (JR/invoke @l_nextPackagePropertiesHashMap :jm_get_1 @l_nextPropertyName)))
            (vreset! l_valueNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 @l_nextPropertyName (JR/invoke @l_node :jm_getChildNodes_0)))
            (if (some? @l_valueNode)
                (do
                (vreset! l_existingElementNodeTextNodeValue (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_valueNode))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "\nIf property: \"") (JR/s @l_nextPropertyName))) (JR/s " is the same as:\n"))) (JR/s "Node: "))) (JR/s (JR/invoke @l_node :jm_getNodeName_0)))) (JR/s " then: "))) (JR/s @l_propertyValue))) (JR/s "=="))) (JR/s @l_existingElementNodeTextNodeValue)) this "addNewProperties")))
                (if (not (== (JR/invoke @l_propertyValue :jm_compareTo_1 @l_existingElementNodeTextNodeValue) 0))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "At least one Property from NameSpaceRequest Package was different from Node" this "addNewProperties")))
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Property Modifications Should Not Occur")))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Adding a new Property: ") (JR/s @l_nextPropertyName))) (JR/s "="))) (JR/s @l_propertyValue)) this "addNewProperties")))
                (vreset! l_newPropertyNode (JR/scall 'ModDomHelper :jm_createTextNode_3 @l_document @l_nextPropertyName @l_propertyValue))
                (JR/invoke @l_node :jm_appendChild_1 @l_newPropertyNode)))))
        @l_node))
(JR/signature 'NameSpaceRequestParams :jm_addNewProperties_3 "Lorg/w3c/dom/Document;Lorg/w3c/dom/Node;Ljava/util/HashMap;" 'jm_addNewProperties_3)

    
(defn jm_isElementValueTextNodeEqual_2 [this p_nextPackagePropertiesHashMap p_node]
  (let [ l_nextPackagePropertiesHashMap (volatile! p_nextPackagePropertiesHashMap) l_node (volatile! p_node) l_propertyValue (volatile! nil) l_valueNode (volatile! nil) l_existingElementNodeTextNodeValue (volatile! nil)](JR/method
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "\nComparing the value property in: ") (JR/s (JR/to-string-of @l_nextPackagePropertiesHashMap)))) (JR/s "\nto node child leaves of node: "))) (JR/s (JR/invoke @l_node :jm_getNodeName_0))) this "isElementValueTextNodeEqual")))
        (vreset! l_propertyValue (JR/invoke @l_nextPackagePropertiesHashMap :jm_get_1 (JR/sget 'DomData "VALUE")))
        (vreset! l_valueNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/sget 'DomData "VALUE") (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (some? @l_valueNode)
            (do
            (vreset! l_existingElementNodeTextNodeValue (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_valueNode))
            (if (== (JR/invoke @l_propertyValue :jm_compareTo_1 @l_existingElementNodeTextNodeValue) 0)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Value Node is the same" this "isElementValueTextNodeEqual")))
                (JR/jreturn true))))
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'NameSpaceRequestParams :jm_isElementValueTextNodeEqual_2 "Ljava/util/HashMap;Lorg/w3c/dom/Node;" 'jm_isElementValueTextNodeEqual_2)

    
(defn jm_isElementValueTextNodeUnique_2 [this p_nextPackagePropertiesHashMap p_elementNodeVector]
  (let [ l_nextPackagePropertiesHashMap (volatile! p_nextPackagePropertiesHashMap) l_elementNodeVector (volatile! p_elementNodeVector) l_size (volatile! nil) l_existingElementNode (volatile! nil) l_index (volatile! nil)](JR/method
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "\nComparing Properties of: ") (JR/s (JR/invoke @l_elementNodeVector :jm_size_0)))) (JR/s " Nodes")) this "isElementValueTextNodeUnique")))
        (vreset! l_size (JR/invoke @l_elementNodeVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_existingElementNode (JR/invoke @l_elementNodeVector :jm_get_1 @l_index))
            (if (JR/invoke this :jm_isElementValueTextNodeEqual_2 @l_nextPackagePropertiesHashMap @l_existingElementNode)
                (do
                (JR/jreturn @l_index)))))
        (int (JR/unchecked-negate (JR/c2i 1))))))
(JR/signature 'NameSpaceRequestParams :jm_isElementValueTextNodeUnique_2 "Ljava/util/HashMap;Lorg/allbinary/util/BasicArrayList;" 'jm_isElementValueTextNodeUnique_2)

    
(defn jm_addChildren_3 [this p_document p_rootNode p_nameSpaceRequestParam]
  (let [ l_document (volatile! p_document) l_rootNode (volatile! p_rootNode) l_nameSpaceRequestParam (volatile! p_nameSpaceRequestParam) l_node (volatile! nil) l_packageVector (volatile! nil) l_size (volatile! nil) l_nextPackageName (volatile! nil) l_nextPackagePropertiesHashMap (volatile! nil) l_elementNodeVector (volatile! nil) l_isElementValueTextNodeUniqueIndex (volatile! nil) l_nodeNameDuplicateNode (volatile! nil) l_nextNode (volatile! nil) l_index (volatile! nil)]
        (vreset! l_node @l_rootNode)
        (vreset! l_packageVector (JR/invoke @l_nameSpaceRequestParam :jm_getPackages_0))
        (vreset! l_size (JR/invoke @l_packageVector :jm_size_0))
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextPackageName (JR/invoke @l_packageVector :jm_get_1 @l_index))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "\nTrying to Add Child to Node: ") :jm_append_1 (JR/invoke @l_node :jm_getNodeName_0)) :jm_append_1 "\nwith new PackageName: ") :jm_append_1 @l_nextPackageName)) this "addChildren")))
            (vreset! l_nextPackagePropertiesHashMap (JR/invoke @l_nameSpaceRequestParam :jm_getPackageProperties_1 @l_index))
            (vreset! l_elementNodeVector (JR/scall 'DomSearchHelper :jm_getAllNodesNoThrow_2 @l_nextPackageName (JR/invoke @l_node :jm_getChildNodes_0)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "\nDocument Contains ") (JR/s (JR/invoke @l_elementNodeVector :jm_size_0)))) (JR/s " Node(s) With Same Name")) this "addChildren")))
            (vreset! l_isElementValueTextNodeUniqueIndex (JR/invoke this :jm_isElementValueTextNodeUnique_2 @l_nextPackagePropertiesHashMap @l_elementNodeVector))
            (if (and (or (== (JR/invoke @l_elementNodeVector :jm_size_0) 0) (== @l_isElementValueTextNodeUniqueIndex (int (JR/unchecked-negate (JR/c2i 1))))) (not (JR/invoke @l_nextPackageName :jm_endsWith_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :BRACKET_CLOSE))))
                (do
                (vreset! l_nextNode (JR/invoke this :jm_createPackageNode_3 @l_document @l_nextPackageName @l_nextPackagePropertiesHashMap))
                (JR/invoke @l_node :jm_appendChild_1 @l_nextNode)
                (vreset! l_node @l_nextNode)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "\nAppended Package: ") (JR/s (JR/invoke @l_node :jm_getNodeName_0))) this "addChildren")
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "\nAppended Document Created: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document))) this "addChildren"))))
                (if (JR/invoke @l_nextPackageName :jm_endsWith_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :BRACKET_CLOSE))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Package is MultiNode: just append" this "addChildren")))
                (vreset! l_nextNode (JR/invoke this :jm_createPackageMultiNode_4 @l_document @l_nameSpaceRequestParam @l_nextPackageName @l_nextPackagePropertiesHashMap))
                (JR/invoke @l_node :jm_appendChild_1 @l_nextNode)
                (vreset! l_node @l_nextNode)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "\nAppended Multinode Element: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document))) this "addChildren"))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Value Node already exists: Now compare (properties to leaf nodes)" this "addChildren")))
                (vreset! l_nodeNameDuplicateNode (JR/invoke @l_elementNodeVector :jm_get_1 @l_isElementValueTextNodeUniqueIndex))
                (vreset! l_node (JR/invoke this :jm_addNewProperties_3 @l_document @l_nodeNameDuplicateNode @l_nextPackagePropertiesHashMap))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "\nDuplicate Node Found: Moving to next child ^" this "addChildre"))))))))
        @l_document))
(JR/signature 'NameSpaceRequestParams :jm_addChildren_3 "Lorg/w3c/dom/Document;Lorg/w3c/dom/Node;Lorg/allbinary/logic/communication/http/request/NameSpaceRequestParam;" 'jm_addChildren_3)

    
(defn jm_addNameSpace_3 [this p_key p_value p_document]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value) l_document (volatile! p_document) l_nameSpaceRequestParam (volatile! nil) l_packageVector (volatile! nil) l_size (volatile! nil) l_packageName (volatile! nil) l_packagePropertiesHashMap (volatile! nil) l_rootNode (volatile! nil) l_index (volatile! nil)](JR/method
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "NameSpace key: ") :jm_append_1 @l_key) :jm_append_1 " Value: ") :jm_append_1 @l_value)) this "addNameSpace")))
        (vreset! l_nameSpaceRequestParam (NameSpaceRequestParam/jnew_2 @l_key @l_value))
        (vreset! l_packageVector (JR/invoke @l_nameSpaceRequestParam :jm_getPackages_0))
        (vreset! l_size (JR/invoke @l_packageVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_packageName (JR/invoke @l_packageVector :jm_get_1 @l_index))
            (vreset! l_packagePropertiesHashMap (JR/invoke @l_nameSpaceRequestParam :jm_getPackageProperties_1 (JR/invoke @l_packageVector :jm_indexOf_1 @l_packageName)))
            (vreset! l_rootNode (JR/invoke this :jm_getRootNode_3 @l_packageName @l_packagePropertiesHashMap @l_document))
            (if (< @l_index (int (JR/unchecked-subtract @l_size 1)))
                (do
                (JR/jreturn (JR/invoke this :jm_addChildren_3 @l_document @l_rootNode @l_nameSpaceRequestParam))))))
        @l_document)))
(JR/signature 'NameSpaceRequestParams :jm_addNameSpace_3 "Ljava/lang/String;Ljava/lang/String;Lorg/w3c/dom/Document;" 'jm_addNameSpace_3)

    
(defn jm_toHashMap_0 [this]
  (let [ l_document (volatile! nil) l_hashMap (volatile! nil) l_keys (volatile! nil) l_keyArray (volatile! nil) l_keySize (volatile! nil) l_key (volatile! nil) l_anyType (volatile! nil) l_className (volatile! nil) l_values (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_keys (JR/invoke (JR/invoke this :jm_getMap_0) :jm_keySet_0))
        (vreset! l_keyArray (JR/invoke @l_keys :jm_toArray_0))
        (vreset! l_keySize (JR/alen @l_keyArray))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "NameSpace Request Size: ") (JR/s (JR/invoke @l_keys :jm_size_0))) this "toHashMap")))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_keySize) (do (JR/vinc l_i 1 :int false))
            (vreset! l_key (JR/aget* @l_keyArray @l_i))
            (vreset! l_anyType (JR/invoke (JR/invoke this :jm_getMap_0) :jm_get_1 @l_key))
            (vreset! l_className (JR/class-name @l_anyType))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Request Param Class: ") (JR/s @l_className)) this "toHashMap")))
            (if (string? (JR/invoke (JR/invoke this :jm_getMap_0) :jm_get_1 @l_key))
                (do
                (vreset! l_value (JR/invoke (JR/invoke this :jm_getMap_0) :jm_get_1 @l_key))
                (if (< (JR/invoke @l_key :jm_indexOf_1 (JR/sget 'NameSpaceRequestParamData "NAME")) 0)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Not NameSpace key: ") (JR/s @l_key))) (JR/s " Value: "))) (JR/s @l_value)) this "toHashMap()")))
                    (JR/invoke @l_hashMap :jm_put_2 (JR/new-string @l_key) (JR/new-string @l_value)))
                    (do
                    (vreset! l_document (JR/invoke this :jm_addNameSpace_3 (JR/new-string @l_key) (JR/new-string @l_value) @l_document)))))
                (if (let [ja (JR/invoke (JR/invoke this :jm_getMap_0) :jm_get_1 @l_key)] (and (some? ja) (.isArray (class ja)) (not (.isPrimitive (.getComponentType (class ja))))))
                (do
                (vreset! l_values (JR/invoke (JR/invoke this :jm_getMap_0) :jm_get_1 @l_key))
                (if (< (JR/invoke @l_key :jm_indexOf_1 (JR/sget 'NameSpaceRequestParamData "NAME")) 0)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Not NameSpace key: ") (JR/s @l_key))) (JR/s " Value: "))) (JR/s (JR/aget* @l_values 0))) this "toHashMap()")))
                    (JR/invoke @l_hashMap :jm_put_2 (JR/new-string @l_key) (JR/new-string (JR/aget* @l_values 0))))
                    (do
                    (vreset! l_document (JR/invoke this :jm_addNameSpace_3 (JR/new-string @l_key) (JR/new-string (JR/aget* @l_values 0)) @l_document)))))))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "NameSpaceRequestParams: ") (JR/s (JR/to-string-of (JR/invoke this :jm_getMap_0))))) (JR/s "\ntoHashMap(): "))) (JR/s (JR/to-string-of @l_hashMap)))) (JR/s "\nDocument Created: "))) (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document))) this "toHashMap()")))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'NameSpaceRequestParamData "DOCUMENT") @l_document)
        @l_hashMap))



