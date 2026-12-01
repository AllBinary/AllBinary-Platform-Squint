;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2007 AllBinary 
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
;; package org.allbinary.input.motion.button

(ns TouchButtonsListBuilder (:require-macros [JR]))

(JR/register 'TouchButtonsListBuilder 'BaseTouchInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :baseTouchInputList nil)
    (JR/fset this :baseTouchInputList (BasicArrayListD/jnew_0))
  this)

(defn jinit_0 [this]
  (BaseTouchInput/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TouchButtonsListBuilder)] (jinit_0 o) o))

    
(defn jm_addList_1 [this p_list]
  (let [ l_list (volatile! p_list) l_size (volatile! nil) l_baseTouchInput (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke (JR/fget this :baseTouchInputList) :jm_size_0))
        (vreset! l_baseTouchInput nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_baseTouchInput (JR/invoke (JR/fget this :baseTouchInputList) :jm_get_1 @l_index))
            (JR/invoke @l_list :jm_addAllList_1 (JR/invoke @l_baseTouchInput :jm_getList_0))))))
(JR/signature 'TouchButtonsListBuilder :jm_addList_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_addList_1)

    
(defn jm_add_1 [this p_baseTouchInput]
  (let [ l_baseTouchInput (volatile! p_baseTouchInput)]
        (JR/invoke (JR/fget this :baseTouchInputList) :jm_add_1 @l_baseTouchInput)))
(JR/signature 'TouchButtonsListBuilder :jm_add_1 "Lorg/allbinary/input/motion/button/BaseTouchInput;" 'jm_add_1)



