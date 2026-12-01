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

(ns DomNodeListHelper (:require-macros [JR]))

(JR/register 'DomNodeListHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'DomNodeListHelper)] (jinit_0 o) o))

    
(defn jm_getVector_1 [p_nodeList]
  (let [this nil l_nodeList (volatile! p_nodeList) l_vector (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke @l_nodeList :jm_getLength_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_vector :jm_add_1 (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 (JR/invoke @l_nodeList :jm_item_1 @l_index)))))
        @l_vector))



