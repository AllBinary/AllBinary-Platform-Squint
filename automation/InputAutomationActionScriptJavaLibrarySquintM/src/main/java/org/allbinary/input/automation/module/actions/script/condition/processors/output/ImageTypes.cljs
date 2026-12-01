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
;; package org.allbinary.input.automation.module.actions.script.condition.processors.output

(ns ImageTypes (:require-macros [JR]))

(JR/register 'ImageTypes nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :vector nil)
    (JR/fset this :vector (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageTypes)] (jinit_0 o) o))

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_nodeList (volatile! nil) l_childNode (volatile! nil) l_nextImageTypeString (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_nodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_childNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ImageActionScriptOutputData "TYPE")) 0)
                (do
                (vreset! l_nextImageTypeString (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                (JR/invoke (JR/invoke this :jm_getVector_0) :jm_add_1 (JR/scall 'InputImageType :jm_getInstance_1 @l_nextImageTypeString)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "ImageTypes Unknown Node")))))))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'ImageTypes)] (jinit_1 o p_node) o))

    
(defn jm_valueOf_1 [p_anyType]
  (let [this nil l_anyType (volatile! p_anyType) l_imageTypes (volatile! nil) l_imageType (volatile! nil) l_index (volatile! nil)]
        (vreset! l_imageTypes (ImageTypes/jnew_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_anyType)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_imageType (JR/scall 'InputImageType :jm_getInstance_1 (JR/aget* @l_anyType @l_index)))
            (JR/invoke (JR/invoke @l_imageTypes :jm_getVector_0) :jm_add_1 @l_imageType)))
        @l_imageTypes))

    
(defn jm_getVector_0 [this]
  (let []
        (JR/fget this :vector)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_newNode (volatile! nil) l_size (volatile! nil) l_imageType (volatile! nil) l_index (volatile! nil)]
        (vreset! l_newNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'ImageActionScriptOutputData "TYPES")))
        (vreset! l_size (JR/invoke (JR/fget this :vector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_imageType (JR/invoke (JR/fget this :vector) :jm_get_1 @l_index))
            (JR/invoke @l_newNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createTextNode_3 @l_document (JR/sget 'ImageActionScriptOutputData "TYPE") (JR/invoke @l_imageType :jm_getName_0)))))
        @l_newNode))
(JR/signature 'ImageTypes :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_size (volatile! nil) l_imageType (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "ImageTypes: ")
        (vreset! l_size (JR/invoke (JR/fget this :vector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_imageType (JR/invoke (JR/fget this :vector) :jm_get_1 @l_index))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_imageType :jm_getName_0))
            (if (< @l_index (int (JR/unchecked-subtract @l_size 1)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 ", ")))))
        (JR/to-string-of @l_stringBuffer)))



