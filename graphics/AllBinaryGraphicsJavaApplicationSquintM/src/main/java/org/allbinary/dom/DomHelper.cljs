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
;; package org.allbinary.dom

(ns DomHelper (:require-macros [JR]))

(JR/register 'DomHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (DomHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (DomHelper/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DomHelper)] (jinit_0 o) o))

    
(defn jm_createDocument_0 [this]
  (let [ l_factory (volatile! nil) l_builder (volatile! nil) l_document (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_factory (javax.xml.parsers.DocumentBuilderFactory/newInstance))
            (vreset! l_builder (JR/invoke @l_factory :jm_newDocumentBuilder_0))
            (vreset! l_document (JR/invoke @l_builder :jm_newDocument_0))
            (JR/jreturn @l_document))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_createDocument_1 [this p_xmlFile]
  (let [ l_xmlFile (volatile! p_xmlFile) l_factory (volatile! nil) l_builder (volatile! nil) l_document (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_factory (javax.xml.parsers.DocumentBuilderFactory/newInstance))
            (vreset! l_builder (JR/invoke @l_factory :jm_newDocumentBuilder_0))
            (vreset! l_document (JR/invoke @l_builder :jm_parse_1 @l_xmlFile))
            (JR/jreturn @l_document))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'DomHelper :jm_createDocument_1 "Ljava/io/File;" 'jm_createDocument_1)

    
(defn jm_toString_1 [this p_document]
  (let [ l_document (volatile! p_document) l_domSource (volatile! nil) l_byteArrayOutputStream (volatile! nil) l_streamResult (volatile! nil) l_copyTransformerFactory (volatile! nil) l_copyTransformer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_domSource (JR/jvm-new javax.xml.transform.dom.DOMSource @l_document))
            (vreset! l_byteArrayOutputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (vreset! l_streamResult (JR/jvm-new javax.xml.transform.stream.StreamResult @l_byteArrayOutputStream))
            (vreset! l_copyTransformerFactory (javax.xml.transform.TransformerFactory/newInstance))
            (vreset! l_copyTransformer (JR/invoke @l_copyTransformerFactory :jm_newTransformer_0))
            (JR/invoke @l_copyTransformer :jm_transform_2 @l_domSource @l_streamResult)
            (JR/jreturn (JR/to-string-of @l_byteArrayOutputStream)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'DomHelper :jm_toString_1 "Lorg/w3c/dom/Document;" 'jm_toString_1)

    
(defn jm_save_2 [this p_file p_document]
  (let [ l_file (volatile! p_file) l_document (volatile! p_document) l_copyTransformerFactory (volatile! nil) l_copyTransformer (volatile! nil) l_domSource (volatile! nil) l_streamResult (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_copyTransformerFactory (javax.xml.transform.TransformerFactory/newInstance))
            (vreset! l_copyTransformer (JR/invoke @l_copyTransformerFactory :jm_newTransformer_0))
            (vreset! l_domSource (JR/jvm-new javax.xml.transform.dom.DOMSource @l_document))
            (JR/invoke @l_file :jm_createNewFile_0)
            (vreset! l_streamResult (JR/jvm-new javax.xml.transform.stream.StreamResult @l_file))
            (JR/invoke @l_copyTransformer :jm_transform_2 @l_domSource @l_streamResult))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'DomHelper :jm_save_2 "Ljava/io/File;Lorg/w3c/dom/Document;" 'jm_save_2)

    
(defn jm_getChildNodeList_2 [this p_nodeName p_nodeList]
  (let [ l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_numberOfNodes (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_numberOfNodes (JR/invoke @l_nodeList :jm_getLength_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfNodes) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_node :jm_getNodeName_0) :jm_compareTo_1 @l_nodeName) 0)
                (do
                (JR/jreturn (JR/invoke @l_node :jm_getChildNodes_0))))))
        (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s @l_nodeName) (JR/s " Node Not Found")))))))
(JR/signature 'DomHelper :jm_getChildNodeList_2 "Ljava/lang/String;Lorg/w3c/dom/NodeList;" 'jm_getChildNodeList_2)

    
(defn jm_getChildrenWithoutTextNodes_2 [this p_nodeName p_nodeList]
  (let [ l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_list (volatile! nil) l_childNodeList (volatile! nil) l_numberOfChildren (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)]
        (vreset! l_list (BasicArrayListD/jnew_0))
        (vreset! l_childNodeList (JR/invoke this :jm_getChildNodeList_2 @l_nodeName @l_nodeList))
        (vreset! l_numberOfChildren (JR/invoke @l_childNodeList :jm_getLength_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfChildren) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_childNodeList :jm_item_1 @l_index))
            (if (not (JR/eq (JR/invoke @l_node :jm_getNodeType_0) (JR/sget 'Node "TEXT_NODE")))
                (do
                (JR/invoke @l_list :jm_add_1 @l_node)))))
        @l_list))
(JR/signature 'DomHelper :jm_getChildrenWithoutTextNodes_2 "Ljava/lang/String;Lorg/w3c/dom/NodeList;" 'jm_getChildrenWithoutTextNodes_2)

    
(defn jm_getWithoutTextNodes_1 [this p_nodeList]
  (let [ l_nodeList (volatile! p_nodeList) l_list (volatile! nil) l_numberOfChildren (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)]
        (vreset! l_list (BasicArrayListD/jnew_0))
        (vreset! l_numberOfChildren (JR/invoke @l_nodeList :jm_getLength_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfChildren) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (not (JR/eq (JR/invoke @l_node :jm_getNodeType_0) (JR/sget 'Node "TEXT_NODE")))
                (do
                (JR/invoke @l_list :jm_add_1 @l_node)))))
        @l_list))
(JR/signature 'DomHelper :jm_getWithoutTextNodes_1 "Lorg/w3c/dom/NodeList;" 'jm_getWithoutTextNodes_1)

    
(defn jm_searchNodeList_2_oLjava_lang_String_Lorg_w3c_dom_NodeList_ [this p_nodeName p_nodeList]
  (let [ l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_numberOfNodes (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_numberOfNodes (JR/invoke @l_nodeList :jm_getLength_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfNodes) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "NodeName: ") (JR/s (JR/invoke @l_node :jm_getNodeName_0))) this "searchNodeList")
            (if (== (JR/invoke (JR/invoke @l_node :jm_getNodeName_0) :jm_compareTo_1 @l_nodeName) 0)
                (do
                (JR/jreturn @l_node)))))
        (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s @l_nodeName) (JR/s " Node Not Found in search")))))))
(JR/signature 'DomHelper :jm_searchNodeList_2 "Ljava/lang/String;Lorg/w3c/dom/NodeList;" 'jm_searchNodeList_2_oLjava_lang_String_Lorg_w3c_dom_NodeList_)

(declare jm_searchNodeList_2_oLjava_lang_String_Lorg_w3c_dom_NodeList_ jm_searchNodeList_2_oLjava_lang_String_Lorg_allbinary_util_BasicArrayList_)
(defn jm_searchNodeList_2 [& jargs]
  (JR/overload "jm_searchNodeList_2" [["Ljava/lang/String;Lorg/w3c/dom/NodeList;" jm_searchNodeList_2_oLjava_lang_String_Lorg_w3c_dom_NodeList_]["Ljava/lang/String;Lorg/allbinary/util/BasicArrayList;" jm_searchNodeList_2_oLjava_lang_String_Lorg_allbinary_util_BasicArrayList_]] (rest jargs) jargs))

    
(defn jm_searchNodeList_2_oLjava_lang_String_Lorg_allbinary_util_BasicArrayList_ [this p_nodeName p_nodeList]
  (let [ l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_numberOfNodes (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_numberOfNodes (JR/invoke @l_nodeList :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfNodes) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nodeList :jm_get_1 @l_index))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "NodeName: ") (JR/s (JR/invoke @l_node :jm_getNodeName_0))) this "searchNodeList")
            (if (== (JR/invoke (JR/invoke @l_node :jm_getNodeName_0) :jm_compareTo_1 @l_nodeName) 0)
                (do
                (JR/jreturn @l_node)))))
        (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s @l_nodeName) (JR/s " Node Not Found in search")))))))
(JR/signature 'DomHelper :jm_searchNodeList_2 "Ljava/lang/String;Lorg/allbinary/util/BasicArrayList;" 'jm_searchNodeList_2_oLjava_lang_String_Lorg_allbinary_util_BasicArrayList_)



