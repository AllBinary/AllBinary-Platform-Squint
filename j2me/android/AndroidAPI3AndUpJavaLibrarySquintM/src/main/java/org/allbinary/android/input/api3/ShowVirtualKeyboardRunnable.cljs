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
;; package org.allbinary.android.input.api3

(ns ShowVirtualKeyboardRunnable (:require-macros [JR]))

(JR/register 'ShowVirtualKeyboardRunnable nil '[java.lang.Runnable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :activity nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_activity]
  (let [ l_activity (volatile! p_activity)]
    nil (jinitfields this)
        (JR/fset this :activity @l_activity))
  this)

(defn jnew_1 [p_activity ]
  (let [o (JR/alloc 'ShowVirtualKeyboardRunnable)] (jinit_1 o p_activity) o))

    
(defn jm_run_0 [this]
  (let [ l_inputMethodManager (volatile! nil) l_viewCompositeInterface (volatile! nil) l_view (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_inputMethodManager (JR/invoke (JR/fget this :activity) :jm_getSystemService_1 (JR/sget 'Context "INPUT_METHOD_SERVICE")))
            (vreset! l_viewCompositeInterface (JR/fget this :activity))
            (if (nil? @l_viewCompositeInterface)
                (do
                (JR/scall 'ForcedLogUtil :jm_log_2 "Activity Null" this)))
            (vreset! l_view (JR/invoke @l_viewCompositeInterface :jm_getView_0))
            (JR/invoke @l_inputMethodManager :jm_toggleSoftInputFromWindow_3 (JR/invoke @l_view :jm_getWindowToken_0) (JR/sget 'InputMethodManager "SHOW_FORCED") 0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))



