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
;; package org.allbinary.data.tree.dom

(ns ModDomHelper (:require-macros [JR]))

(JR/register 'ModDomHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ModDomHelper)] (jinit_0 o) o))

    
(defn jm_createTextNode_3 [p_document p_name p_text]
  (let [this nil l_document (volatile! p_document) l_name (volatile! p_name) l_text (volatile! p_text) l_newValueNode (volatile! nil) l_newValueTextNode (volatile! nil)]
        (vreset! l_newValueNode (JR/invoke @l_document :jm_createElement_1 @l_name))
        (vreset! l_newValueTextNode (JR/invoke @l_document :jm_createTextNode_1 @l_text))
        (JR/invoke @l_newValueNode :jm_appendChild_1 @l_newValueTextNode)
        @l_newValueNode))

    
(defn jm_createValueNode_2 [p_document p_text]
  (let [this nil l_document (volatile! p_document) l_text (volatile! p_text)]
        (ModDomHelper/jm_createTextNode_3 @l_document (JR/sget 'DomData "VALUE") @l_text)))

    
(defn jm_createNameNode_2 [p_document p_text]
  (let [this nil l_document (volatile! p_document) l_text (volatile! p_text)]
        (ModDomHelper/jm_createTextNode_3 @l_document (JR/sget 'DomData "NAME") @l_text)))

    
(defn jm_createIndexNode_2 [p_document p_index]
  (let [this nil l_document (volatile! p_document) l_index (volatile! p_index)]
        (ModDomHelper/jm_createTextNode_3 @l_document (JR/sget 'DomData "INDEX") (JR/to-string-of (long @l_index)))))

    
(defn jm_createNameValueNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_Ljava_lang_String_ [p_document p_elementName p_nameText p_valueText]
  (let [this nil l_document (volatile! p_document) l_elementName (volatile! p_elementName) l_nameText (volatile! p_nameText) l_valueText (volatile! p_valueText) l_newNode (volatile! nil)]
        (vreset! l_newNode (JR/invoke @l_document :jm_createElement_1 @l_elementName))
        (JR/invoke @l_newNode :jm_appendChild_1 (ModDomHelper/jm_createNameNode_2 @l_document @l_nameText))
        (JR/invoke @l_newNode :jm_appendChild_1 (ModDomHelper/jm_createValueNode_2 @l_document @l_valueText))
        @l_newNode))

(declare jm_createNameValueNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_Ljava_lang_String_ jm_createNameValueNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_Lorg_allbinary_util_BasicArrayList_)
(defn jm_createNameValueNodes_4 [& jargs]
  (JR/overload "jm_createNameValueNodes_4" [["Lorg/w3c/dom/Document;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" jm_createNameValueNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_Ljava_lang_String_]["Lorg/w3c/dom/Document;Ljava/lang/String;Ljava/lang/String;Lorg/allbinary/util/BasicArrayList;" jm_createNameValueNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_Lorg_allbinary_util_BasicArrayList_]] jargs jargs))

    
(defn jm_createNameValueNodes_3_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_ [p_document p_elementNameAndNameText p_valueText]
  (let [this nil l_document (volatile! p_document) l_elementNameAndNameText (volatile! p_elementNameAndNameText) l_valueText (volatile! p_valueText) l_newNode (volatile! nil)]
        (vreset! l_newNode (ModDomHelper/jm_createNameValueNodes_4 @l_document @l_elementNameAndNameText @l_elementNameAndNameText @l_valueText))
        @l_newNode))

(declare jm_createNameValueNodes_3_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_ jm_createNameValueNodes_3_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_util_HashMap_ jm_createNameValueNodes_3_oLorg_w3c_dom_Document_Lorg_w3c_dom_Node_Ljava_util_HashMap_)
(defn jm_createNameValueNodes_3 [& jargs]
  (JR/overload "jm_createNameValueNodes_3" [["Lorg/w3c/dom/Document;Ljava/lang/String;Ljava/lang/String;" jm_createNameValueNodes_3_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_]["Lorg/w3c/dom/Document;Ljava/lang/String;Ljava/util/HashMap;" jm_createNameValueNodes_3_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_util_HashMap_]["Lorg/w3c/dom/Document;Lorg/w3c/dom/Node;Ljava/util/HashMap;" jm_createNameValueNodes_3_oLorg_w3c_dom_Document_Lorg_w3c_dom_Node_Ljava_util_HashMap_]] jargs jargs))

    
(defn jm_createNameValueIndexNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_ILjava_lang_String_ [p_document p_elementNameAndNameText p_index p_valueText]
  (let [this nil l_document (volatile! p_document) l_elementNameAndNameText (volatile! p_elementNameAndNameText) l_index (volatile! p_index) l_valueText (volatile! p_valueText) l_newNode (volatile! nil)]
        (vreset! l_newNode (ModDomHelper/jm_createNameValueNodes_3 @l_document @l_elementNameAndNameText @l_valueText))
        (JR/invoke @l_newNode :jm_appendChild_1 (ModDomHelper/jm_createIndexNode_2 @l_document @l_index))
        @l_newNode))

(declare jm_createNameValueIndexNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_ILjava_lang_String_ jm_createNameValueIndexNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_Lorg_allbinary_util_BasicArrayList_)
(defn jm_createNameValueIndexNodes_4 [& jargs]
  (JR/overload "jm_createNameValueIndexNodes_4" [["Lorg/w3c/dom/Document;Ljava/lang/String;ILjava/lang/String;" jm_createNameValueIndexNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_ILjava_lang_String_]["Lorg/w3c/dom/Document;Ljava/lang/String;Ljava/lang/String;Lorg/allbinary/util/BasicArrayList;" jm_createNameValueIndexNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_Lorg_allbinary_util_BasicArrayList_]] jargs jargs))

    
(defn jm_createNameValueNodes_3_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_util_HashMap_ [p_document p_rootNode p_hashMap]
  (let [this nil l_document (volatile! p_document) l_rootNode (volatile! p_rootNode) l_hashMap (volatile! p_hashMap) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 @l_rootNode))
        (ModDomHelper/jm_createNameValueNodes_3 @l_document @l_node @l_hashMap)))

    
(defn jm_createNameValueNodes_3_oLorg_w3c_dom_Document_Lorg_w3c_dom_Node_Ljava_util_HashMap_ [p_document p_node p_hashMap]
  (let [this nil l_document (volatile! p_document) l_node (volatile! p_node) l_hashMap (volatile! p_hashMap) l_stringUtil (volatile! nil) l_keySet (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_objectKey (volatile! nil) l_name (volatile! nil) l_anyType (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_keySet (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_keyArray (JR/invoke @l_keySet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_keyArray))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_objectKey (JR/aget* @l_keyArray @l_i))
            (vreset! l_name @l_objectKey)
            (vreset! l_anyType (JR/invoke @l_hashMap :jm_get_1 @l_objectKey))
            (if (nil? @l_anyType)
                (do
                (vreset! l_value (JR/fget @l_stringUtil :EMPTY_STRING))
                (JR/invoke @l_node :jm_appendChild_1 (ModDomHelper/jm_createNameValueNodes_3 @l_document @l_name @l_value)))
                (if (string? @l_anyType)
                (do
                (vreset! l_value (JR/invoke @l_stringUtil :jm_getNonNull_1 @l_anyType))
                (JR/invoke @l_node :jm_appendChild_1 (ModDomHelper/jm_createNameValueNodes_3 @l_document @l_name @l_value)))
                (if (JR/instance-of @l_anyType java.util.HashMap)
                (do
                (JR/invoke @l_node :jm_appendChild_1 (ModDomHelper/jm_createNameValueNodes_3 @l_document @l_name @l_hashMap)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "HashMap value is the wrong instance and is: ") (JR/s (JR/scall 'ClassUtil :jm_viewAll_2 @l_anyType (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))))))))))))
        @l_node))

    
(defn jm_createNameValueNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_Lorg_allbinary_util_BasicArrayList_ [p_document p_rootNodeName p_duplicateNodeName p_valueVector]
  (let [this nil l_document (volatile! p_document) l_rootNodeName (volatile! p_rootNodeName) l_duplicateNodeName (volatile! p_duplicateNodeName) l_valueVector (volatile! p_valueVector) l_stringUtil (volatile! nil) l_node (volatile! nil) l_size (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 @l_rootNodeName))
        (vreset! l_size (JR/invoke @l_valueVector :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_value (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_valueVector :jm_get_1 @l_i)))
            (JR/invoke @l_node :jm_appendChild_1 (ModDomHelper/jm_createNameValueNodes_3 @l_document @l_duplicateNodeName @l_value))))
        @l_node))

    
(defn jm_createNameValueIndexNodes_4_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_lang_String_Lorg_allbinary_util_BasicArrayList_ [p_document p_rootNodeName p_duplicateNodeName p_valueVector]
  (let [this nil l_document (volatile! p_document) l_rootNodeName (volatile! p_rootNodeName) l_duplicateNodeName (volatile! p_duplicateNodeName) l_valueVector (volatile! p_valueVector) l_stringUtil (volatile! nil) l_node (volatile! nil) l_size (volatile! nil) l_value (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 @l_rootNodeName))
        (vreset! l_size (JR/invoke @l_valueVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_value (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_valueVector :jm_get_1 @l_index)))
            (JR/invoke @l_node :jm_appendChild_1 (ModDomHelper/jm_createNameValueIndexNodes_4 @l_document @l_duplicateNodeName @l_index @l_value))))
        @l_node))

    
(defn jm_createNodeWithValueNodes_3_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_util_HashMap_ [p_document p_rootNode p_hashMap]
  (let [this nil l_document (volatile! p_document) l_rootNode (volatile! p_rootNode) l_hashMap (volatile! p_hashMap) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 @l_rootNode))
        (ModDomHelper/jm_createNodeWithValueNodes_3 @l_document @l_node @l_hashMap)))

(declare jm_createNodeWithValueNodes_3_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_util_HashMap_ jm_createNodeWithValueNodes_3_oLorg_w3c_dom_Document_Lorg_w3c_dom_Node_Ljava_util_HashMap_)
(defn jm_createNodeWithValueNodes_3 [& jargs]
  (JR/overload "jm_createNodeWithValueNodes_3" [["Lorg/w3c/dom/Document;Ljava/lang/String;Ljava/util/HashMap;" jm_createNodeWithValueNodes_3_oLorg_w3c_dom_Document_Ljava_lang_String_Ljava_util_HashMap_]["Lorg/w3c/dom/Document;Lorg/w3c/dom/Node;Ljava/util/HashMap;" jm_createNodeWithValueNodes_3_oLorg_w3c_dom_Document_Lorg_w3c_dom_Node_Ljava_util_HashMap_]] jargs jargs))

    
(defn jm_createNodeWithValueNodes_3_oLorg_w3c_dom_Document_Lorg_w3c_dom_Node_Ljava_util_HashMap_ [p_document p_node p_hashMap]
  (let [this nil l_document (volatile! p_document) l_node (volatile! p_node) l_hashMap (volatile! p_hashMap) l_stringUtil (volatile! nil) l_keySet (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_name (volatile! nil) l_anyType (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_keySet (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_keyArray (JR/invoke @l_keySet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_keyArray))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_name (JR/aget* @l_keyArray @l_i))
            (vreset! l_anyType (JR/invoke @l_hashMap :jm_get_1 @l_name))
            (vreset! l_value (JR/invoke @l_stringUtil :jm_getNonNull_1 @l_anyType))
            (JR/invoke @l_node :jm_appendChild_1 (ModDomHelper/jm_createTextNode_3 @l_document @l_name @l_value))))
        @l_node))



