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

(ns DomSearchHelper (:require-macros [JR]))

(JR/register 'DomSearchHelper nil '[])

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
  (let [o (JR/alloc 'DomSearchHelper)] (jinit_0 o) o))

    
(defn jm_getNodeNoThrow_2 [p_nodeName p_nodeList]
  (let [this nil l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_numberOfNodes (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_numberOfNodes (JR/invoke @l_nodeList :jm_getLength_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfNodes) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_node :jm_getNodeName_0) :jm_compareTo_1 @l_nodeName) 0)
                (do
                (JR/jreturn @l_node)))))
        nil)))

    
(defn jm_getNode_2 [p_nodeName p_nodeList]
  (let [this nil l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_node (volatile! nil)]
        (vreset! l_node (DomSearchHelper/jm_getNodeNoThrow_2 @l_nodeName @l_nodeList))
        (if (some? @l_node)
            (do
            @l_node)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s @l_nodeName) (JR/s " Node Not Found in search"))))))))

    
(defn jm_getChildNodeList_2 [p_nodeName p_nodeList]
  (let [this nil l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_node (volatile! nil)]
        (vreset! l_node (DomSearchHelper/jm_getNode_2 @l_nodeName @l_nodeList))
        (JR/invoke @l_node :jm_getChildNodes_0)))

    
(defn jm_getAllNodes_2 [p_nodeName p_nodeList]
  (let [this nil l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_vector (volatile! nil)]
        (vreset! l_vector (DomSearchHelper/jm_getAllNodesNoThrow_2 @l_nodeName @l_nodeList))
        (if (nil? @l_vector)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s @l_nodeName) (JR/s " Node Not Found in search")))))
            (do
            @l_vector))))

    
(defn jm_getAllNodesNoThrow_2 [p_nodeName p_nodeList]
  (let [this nil l_nodeName (volatile! p_nodeName) l_nodeList (volatile! p_nodeList) l_nodeVector (volatile! nil) l_numberOfNodes (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)]
        (vreset! l_nodeVector (BasicArrayListD/jnew_0))
        (vreset! l_numberOfNodes (JR/invoke @l_nodeList :jm_getLength_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfNodes) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_node :jm_getNodeName_0) :jm_compareTo_1 @l_nodeName) 0)
                (do
                (JR/invoke @l_nodeVector :jm_add_1 @l_node)))))
        @l_nodeVector))



