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

(ns AndroidTitleProgressBar (:require-macros [JR]))

(JR/register 'AndroidTitleProgressBar 'ProgressCanvas '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :showTitleProgressBarRunnable nil)
  (JR/fdefault this :dismissTitleProgressBarRunnable nil)
  (JR/fdefault this :progressDialogPortionSetProgressRunnable nil)
  (JR/fdefault this :progressDialogSetProgressRunnable nil)
  (JR/fdefault this :progressActivity nil)
  (JR/fdefault this :portion 0)
    (JR/fset this :showTitleProgressBarRunnable (AndroidTitleProgressBar_ShowTitleProgressBarRunnable/jnew_1 this this))
    (JR/fset this :dismissTitleProgressBarRunnable (AndroidTitleProgressBar_DismissTitleProgressBarRunnable/jnew_1 this this))
    (JR/fset this :progressDialogPortionSetProgressRunnable (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable/jnew_1 this this))
    (JR/fset this :progressDialogSetProgressRunnable (AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable/jnew_1 this this))
    (JR/fset this :progressActivity (JR/sget 'NullProgressActivity "NULL_PROGRESS_ACTIVITY"))
    (JR/fset this :portion 0)
  this)

    
(defn jinit_3 [this p_title p_backgroundBasicColor p_foregroundBasicColor]
  (let [ l_title (volatile! p_title) l_backgroundBasicColor (volatile! p_backgroundBasicColor) l_foregroundBasicColor (volatile! p_foregroundBasicColor)]
        (ProgressCanvas/jinit_3 this @l_title @l_backgroundBasicColor @l_foregroundBasicColor) (jinitfields this))
  this)

(defn jnew_3 [p_title p_backgroundBasicColor p_foregroundBasicColor ]
  (let [o (JR/alloc 'AndroidTitleProgressBar)] (jinit_3 o p_title p_backgroundBasicColor p_foregroundBasicColor) o))

    
(defn jm_init_1 [this p_activity]
  (let [ l_activity (volatile! p_activity)]
        (JR/fset this :progressActivity @l_activity)))
(JR/signature 'AndroidTitleProgressBar :jm_init_1 "Lorg/allbinary/android/activity/ProgressActivityInterface;" 'jm_init_1)

    
(defn jm_isInitialized_0 [this]
  (let []
        (if (not (JR/eq (JR/fget this :progressActivity) (JR/sget 'NullProgressActivity "NULL_PROGRESS_ACTIVITY")))
            (do
            true)
            (do
            false))))

    
(defn jm_start_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :START_METHOD_NAME))
            (JR/invoke-super 'ProgressCanvas this :jm_start_0)
            (JR/invoke (JR/fget this :progressActivity) :jm_runOnUiThread_1 (JR/fget this :showTitleProgressBarRunnable)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :START_METHOD_NAME) @l_e)) :else (throw jt)))))))

    
(defn jm_end_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :END_METHOD_NAME))
            (JR/invoke (JR/fget this :progressActivity) :jm_runOnUiThread_1 (JR/fget this :dismissTitleProgressBarRunnable))
            (JR/invoke-super 'ProgressCanvas this :jm_end_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :END_METHOD_NAME) @l_e)) :else (throw jt)))))))

    
(defn jm_addPortion_3 [this p_value p_text p_index]
  (let [ l_value (volatile! p_value) l_text (volatile! p_text) l_index (volatile! p_index) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'ProgressCanvas this :jm_addPortion_3 @l_value @l_text @l_index)
            (JR/fset this :portion @l_value)
            (JR/invoke (JR/fget this :progressActivity) :jm_runOnUiThread_1 (JR/fget this :progressDialogPortionSetProgressRunnable)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :ADD_PORTION) @l_e)) :else (throw jt)))))))
(JR/signature 'AndroidTitleProgressBar :jm_addPortion_3 "ILjava/lang/String;I" 'jm_addPortion_3)

    
(defn jm_addNormalPortion_2 [this p_value p_text]
  (let [ l_value (volatile! p_value) l_text (volatile! p_text) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'ProgressCanvas this :jm_addNormalPortion_2 @l_value @l_text)
            (JR/fset this :portion @l_value)
            (JR/invoke (JR/fget this :progressActivity) :jm_runOnUiThread_1 (JR/fget this :progressDialogPortionSetProgressRunnable)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :ADD_PORTION) @l_e)) :else (throw jt)))))))
(JR/signature 'AndroidTitleProgressBar :jm_addNormalPortion_2 "ILjava/lang/String;" 'jm_addNormalPortion_2)

    
(defn jm_setValue_1 [this p_value]
  (let [ l_value (volatile! p_value) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'ProgressCanvas this :jm_setValue_1 @l_value)
            (JR/invoke (JR/fget this :progressActivity) :jm_runOnUiThread_1 (JR/fget this :progressDialogSetProgressRunnable)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setValue" @l_e)) :else (throw jt)))))))
(JR/signature 'AndroidTitleProgressBar :jm_setValue_1 "I" 'jm_setValue_1)

    
(defn jm_waitUntilDisplayed_0 [this]
  (let []
        nil))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        nil))
(JR/signature 'AndroidTitleProgressBar :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)


(ns AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable (:require-macros [JR]))

(JR/register 'AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable nil '[java.lang.Runnable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :androidTitleProgressBar nil)
  this)

        
(defn jinit_1 [this p_androidTitleProgressBar]
  (let [ l_androidTitleProgressBar (volatile! p_androidTitleProgressBar)]
    nil (jinitfields this)
            (JR/fset this :androidTitleProgressBar @l_androidTitleProgressBar))
  this)

(defn jnew_1 [jouter p_androidTitleProgressBar ]
  (let [o (JR/alloc 'AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable)] (JR/fset o :jouter jouter) (jinit_1 o p_androidTitleProgressBar) o))

        
(defn jm_run_0 [this]
  (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_value (volatile! nil) l_e (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (try (do
                (vreset! l_value (JR/d2i (JR/invoke (JR/fget this :androidTitleProgressBar) :jm_getValue_0)))
                (JR/invoke (JR/fget (JR/fget this :androidTitleProgressBar) :progressActivity) :jm_onTitleProgressBarSetProgress_1 @l_value))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))


(ns AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable (:require-macros [JR]))

(JR/register 'AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable nil '[java.lang.Runnable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :androidTitleProgressBar nil)
  this)

        
(defn jinit_1 [this p_androidTitleProgressBar]
  (let [ l_androidTitleProgressBar (volatile! p_androidTitleProgressBar)]
    nil (jinitfields this)
            (JR/fset this :androidTitleProgressBar @l_androidTitleProgressBar))
  this)

(defn jnew_1 [jouter p_androidTitleProgressBar ]
  (let [o (JR/alloc 'AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable)] (JR/fset o :jouter jouter) (jinit_1 o p_androidTitleProgressBar) o))

        
(defn jm_run_0 [this]
  (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_value (volatile! nil) l_e (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (try (do
                (vreset! l_value (JR/i32 (JR/add (JR/invoke (JR/fget this :androidTitleProgressBar) :jm_getValue_0) (/ (double (JR/invoke (JR/fget this :androidTitleProgressBar) :jm_getMaxValue_0)) (JR/fget (JR/fget this :androidTitleProgressBar) :portion)))))
                (JR/invoke (JR/fget (JR/fget this :androidTitleProgressBar) :progressActivity) :jm_onTitleProgressBarSetProgress_1 @l_value))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))


(ns AndroidTitleProgressBar_ShowTitleProgressBarRunnable (:require-macros [JR]))

(JR/register 'AndroidTitleProgressBar_ShowTitleProgressBarRunnable nil '[java.lang.Runnable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :androidTitleProgressBar nil)
  this)

        
(defn jinit_1 [this p_androidTitleProgressBar]
  (let [ l_androidTitleProgressBar (volatile! p_androidTitleProgressBar)]
    nil (jinitfields this)
            (JR/fset this :androidTitleProgressBar @l_androidTitleProgressBar))
  this)

(defn jnew_1 [jouter p_androidTitleProgressBar ]
  (let [o (JR/alloc 'AndroidTitleProgressBar_ShowTitleProgressBarRunnable)] (JR/fset o :jouter jouter) (jinit_1 o p_androidTitleProgressBar) o))

        
(defn jm_run_0 [this]
  (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_maxValue (volatile! nil) l_e (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (try (do
                (vreset! l_maxValue (JR/d2i (JR/invoke (JR/fget this :androidTitleProgressBar) :jm_getMaxValue_0)))
                (JR/invoke (JR/fget (JR/fget this :androidTitleProgressBar) :progressActivity) :jm_onShowTitleProgressBar_2 @l_maxValue false))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))


(ns AndroidTitleProgressBar_DismissTitleProgressBarRunnable (:require-macros [JR]))

(JR/register 'AndroidTitleProgressBar_DismissTitleProgressBarRunnable nil '[java.lang.Runnable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :androidTitleProgressBar nil)
  this)

        
(defn jinit_1 [this p_androidTitleProgressBar]
  (let [ l_androidTitleProgressBar (volatile! p_androidTitleProgressBar)]
    nil (jinitfields this)
            (JR/fset this :androidTitleProgressBar @l_androidTitleProgressBar))
  this)

(defn jnew_1 [jouter p_androidTitleProgressBar ]
  (let [o (JR/alloc 'AndroidTitleProgressBar_DismissTitleProgressBarRunnable)] (JR/fset o :jouter jouter) (jinit_1 o p_androidTitleProgressBar) o))

        
(defn jm_run_0 [this]
  (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (try (do
                (JR/invoke (JR/fget (JR/fget this :androidTitleProgressBar) :progressActivity) :jm_onDismissTitleProgressBar_0))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))



