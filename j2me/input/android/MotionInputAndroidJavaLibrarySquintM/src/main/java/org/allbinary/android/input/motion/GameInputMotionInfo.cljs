;;
;; AllBinary Open License Version 1
;; Copyright (c) 2009 AllBinary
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
;; package org.allbinary.android.input.motion

(ns GameInputMotionInfo (:require-macros [JR]))

(JR/register 'GameInputMotionInfo nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MAX_API 0)
  (JR/fdefault this :MAX_POINTERS 0)
  this)

    
(defn jinit_2 [this p_maxApi p_maxPointers]
  (let [ l_maxApi (volatile! p_maxApi) l_maxPointers (volatile! p_maxPointers)]
    nil (jinitfields this)
        (JR/fset this :MAX_API @l_maxApi)
        (JR/fset this :MAX_POINTERS @l_maxPointers))
  this)

(defn jnew_2 [p_maxApi p_maxPointers ]
  (let [o (JR/alloc 'GameInputMotionInfo)] (jinit_2 o p_maxApi p_maxPointers) o))



