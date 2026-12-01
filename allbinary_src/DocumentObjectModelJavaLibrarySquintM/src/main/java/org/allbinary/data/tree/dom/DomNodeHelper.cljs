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

(ns DomNodeHelper (:require-macros [JR]))

(JR/register 'DomNodeHelper nil '[])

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
  (let [o (JR/alloc 'DomNodeHelper)] (jinit_0 o) o))

    
(defn jm_getFirstChildElement_1 [p_parentNode]
  (let [this nil l_parentNode (volatile! p_parentNode) l_node (volatile! nil) l_nodeList (volatile! nil) l_index (volatile! nil)]
        (vreset! l_node (JR/invoke @l_parentNode :jm_getFirstChild_0))
        (if (and (some? @l_node) (not (JR/eq (JR/invoke @l_node :jm_getNodeType_0) (JR/sget 'Node "ELEMENT_NODE"))))
            (do
            (vreset! l_nodeList (JR/invoke @l_parentNode :jm_getChildNodes_0))
            (do (vreset! l_index 0)
                (JR/jfor true false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
                (if (JR/eq (JR/invoke @l_node :jm_getNodeType_0) 1)
                    (do
                    (JR/jbreak)))))))
        @l_node))

    
(defn jm_getTextNodeValue_1 [p_node]
  (let [this nil l_node (volatile! p_node) l_nodeTextNode (volatile! nil)]
        (vreset! l_nodeTextNode (JR/invoke @l_node :jm_getFirstChild_0))
        (if (some? @l_nodeTextNode)
            (do
            (JR/invoke @l_nodeTextNode :jm_getNodeValue_0))
            (do
            (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))

    
(defn jm_getTextNodeValue_2 [p_nodeName p_nodeList]
  (let [this nil l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_node (volatile! nil)]
        (vreset! l_node (JR/scall 'DomSearchHelper :jm_getNode_2 @l_nodeName @l_nodeList))
        (DomNodeHelper/jm_getTextNodeValue_1 @l_node)))

    
(defn jm_getTextNodesValue_1 [p_node]
  (let [this nil l_node (volatile! p_node) l_stringBuffer (volatile! nil) l_nodeList (volatile! nil) l_nodeTextNode (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_nodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nodeTextNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (JR/eq (JR/invoke @l_nodeTextNode :jm_getNodeType_0) (JR/sget 'Node "TEXT_NODE"))
                (do
                (if (some? @l_nodeTextNode)
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_nodeTextNode :jm_getNodeValue_0))))))))
        (JR/to-string-of @l_stringBuffer)))



