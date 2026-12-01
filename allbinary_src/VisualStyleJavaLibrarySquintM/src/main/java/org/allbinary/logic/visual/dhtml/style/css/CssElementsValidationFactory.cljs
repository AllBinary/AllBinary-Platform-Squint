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
;; package org.allbinary.logic.visual.dhtml.style.css

(ns CssElementsValidationFactory (:require-macros [JR]))

(JR/register 'CssElementsValidationFactory nil '[])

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
  (let [o (JR/alloc 'CssElementsValidationFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1_oLorg_allbinary_util_BasicArrayList_ [p_cssElementStyleNodeList]
  (let [this nil l_cssElementStyleNodeList (volatile! p_cssElementStyleNodeList) l_styles (volatile! nil) l_size (volatile! nil) l_cssElementStyleNode (volatile! nil) l_cssValidationInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_styles (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke @l_cssElementStyleNodeList :jm_size_0))
        (vreset! l_cssElementStyleNode nil)
        (vreset! l_cssValidationInterface nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_cssElementStyleNode (JR/invoke @l_cssElementStyleNodeList :jm_get_1 @l_index))
            (vreset! l_cssValidationInterface (JR/scall 'CssElementValidationFactory :jm_getInstance_1 @l_cssElementStyleNode))
            (JR/invoke @l_styles :jm_add_1 @l_cssValidationInterface)))
        @l_styles))

(declare jm_getInstance_1_oLorg_allbinary_util_BasicArrayList_ jm_getInstance_1_oLjava_util_HashMap_)
(defn jm_getInstance_1 [& jargs]
  (JR/overload "jm_getInstance_1" [["Lorg/allbinary/util/BasicArrayList;" jm_getInstance_1_oLorg_allbinary_util_BasicArrayList_]["Ljava/util/HashMap;" jm_getInstance_1_oLjava_util_HashMap_]] jargs jargs))

    
(defn jm_getInstance_1_oLjava_util_HashMap_ [p_hashMap]
  (let [this nil l_hashMap (volatile! p_hashMap) l_styles (volatile! nil)]
        (vreset! l_styles (BasicArrayListD/jnew_0))
        @l_styles))



