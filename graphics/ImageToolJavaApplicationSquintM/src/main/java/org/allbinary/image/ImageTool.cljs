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
;; package org.allbinary.image

(ns ImageTool (:require-macros [JR]))

(JR/register 'ImageTool nil '[])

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

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageTool)] (jinit_0 o) o))

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args)]
        (java.awt.EventQueue/invokeLater (let [] (JR/anon 'ARunnable nil {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (try (do
                    (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :START) jthis (JR/fget @l_commonStrings :RUN))
                    (JR/invoke (ImageToolJFrame/jnew_0) :jm_setVisible_1 true))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) jthis (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))} [])))))



