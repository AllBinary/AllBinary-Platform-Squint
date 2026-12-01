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
;; package org.allbinary.graphics.canvas.transition.progress

(ns ProgressRunnable (:require-macros [JR]))

(JR/register 'ProgressRunnable 'ARunnable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :midletActivity nil)
  (JR/fdefault this :progressCanvas nil)
  this)

    
(defn jinit_2 [this p_midletActivity p_progressCanvas]
  (let [ l_midletActivity (volatile! p_midletActivity) l_progressCanvas (volatile! p_progressCanvas) l_midletActivity2 (volatile! nil)]
    (ARunnable/jinit_0 this) (jinitfields this)
        (vreset! l_midletActivity2 @l_midletActivity)
        (JR/fset this :midletActivity @l_midletActivity2)
        (JR/fset this :progressCanvas @l_progressCanvas))
  this)

(defn jnew_2 [p_midletActivity p_progressCanvas ]
  (let [o (JR/alloc 'ProgressRunnable)] (jinit_2 o p_midletActivity p_progressCanvas) o))

    
(defn jm_run_0 [this]
  (let []
        nil))



