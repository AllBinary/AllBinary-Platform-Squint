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
;; package org.allbinary.logic.visual.dhtml.style.css.property

(ns CssPropertiesValidationFactory (:require-macros [JR]))

(JR/register 'CssPropertiesValidationFactory nil '[])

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
  (let [o (JR/alloc 'CssPropertiesValidationFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1_oLorg_w3c_dom_NodeList_ [p_nodeList]
  (let [this nil l_nodeList (volatile! p_nodeList) l_propertiesVector (volatile! nil) l_node (volatile! nil) l_cssPropertyValidationInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_propertiesVector (BasicArrayListD/jnew_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_node :jm_getNodeName_0) :jm_compareTo_1 (JR/fget (JR/scall 'CssPropertyData :jm_getInstance_0) :NAME)) 0)
                (do
                (vreset! l_cssPropertyValidationInterface (JR/scall 'CssPropertyValidationFactory :jm_getInstance_1 @l_node))
                (JR/invoke @l_propertiesVector :jm_add_1 @l_cssPropertyValidationInterface)))))
        @l_propertiesVector))

(declare jm_getInstance_1_oLorg_w3c_dom_NodeList_ jm_getInstance_1_oLjava_util_HashMap_)
(defn jm_getInstance_1 [& jargs]
  (JR/overload "jm_getInstance_1" [["Lorg/w3c/dom/NodeList;" jm_getInstance_1_oLorg_w3c_dom_NodeList_]["Ljava/util/HashMap;" jm_getInstance_1_oLjava_util_HashMap_]] jargs jargs))

    
(defn jm_getInstance_1_oLjava_util_HashMap_ [p_hashMap]
  (let [this nil l_hashMap (volatile! p_hashMap) l_styles (volatile! nil)]
        (vreset! l_styles (BasicArrayListD/jnew_0))
        @l_styles))



