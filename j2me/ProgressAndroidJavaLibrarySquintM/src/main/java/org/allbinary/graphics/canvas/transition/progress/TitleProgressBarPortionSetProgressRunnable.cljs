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

(ns TitleProgressBarPortionSetProgressRunnable (:require-macros [JR]))

(JR/register 'TitleProgressBarPortionSetProgressRunnable 'ProgressRunnable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_midletActivity p_progressCanvas]
  (let [ l_midletActivity (volatile! p_midletActivity) l_progressCanvas (volatile! p_progressCanvas)]
        (ProgressRunnable/jinit_2 this @l_midletActivity @l_progressCanvas) (jinitfields this))
  this)

(defn jnew_2 [p_midletActivity p_progressCanvas ]
  (let [o (JR/alloc 'TitleProgressBarPortionSetProgressRunnable)] (jinit_2 o p_midletActivity p_progressCanvas) o))

    
(defn jm_run_0 [this]
  (let [ l_progressCanvas (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_progressCanvas (JR/fget this :progressCanvas))
            (JR/invoke (JR/fget this :midletActivity) :jm_onSetProgress_2 (JR/d2i (JR/add (JR/invoke (JR/fget this :progressCanvas) :jm_getValue_0) (/ (double (JR/invoke (JR/fget this :progressCanvas) :jm_getMaxValue_0)) (JR/f32 (JR/invoke @l_progressCanvas :jm_getPortion_0))))) (JR/invoke (JR/fget this :progressCanvas) :jm_getText_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))



