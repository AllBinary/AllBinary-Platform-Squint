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
;; package org.allbinary.canvas

(ns AndroidGameStatistics (:require-macros [JR]))

(JR/register 'AndroidGameStatistics 'BaseGameStatistics '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :view nil)
  (JR/fdefault this :totalOnDraws 0)
  (JR/fdefault this :ANDROID_STRING_ARRAY nil)
  (JR/fdefault this :TOTAL_ONDRAWS nil)
  (JR/fdefault this :ONDRAWS_RATE nil)
    (JR/fset this :view (JR/sget 'BaseViewWrapper "NULL_VIEW_WRAPPER"))
    (JR/fset this :ANDROID_STRING_ARRAY (JR/anew "String" 1 14))
    (JR/fset this :TOTAL_ONDRAWS " Total onDraws: ")
    (JR/fset this :ONDRAWS_RATE " onDraws(/10) Sec: ")
  this)

    
(defn jinit_0 [this]
  (let [ l_stringUtil (volatile! nil) l_index (volatile! nil)]
    (BaseGameStatistics/jinit_0 this) (jinitfields this)
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen (JR/fget this :ANDROID_STRING_ARRAY))) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :ANDROID_STRING_ARRAY) @l_index (JR/fget @l_stringUtil :EMPTY_STRING)))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidGameStatistics)] (jinit_0 o) o))

    
(defn jm_initView_1 [this p_view]
  (let [ l_view (volatile! p_view)]
        (JR/invoke-super 'BaseGameStatistics this :jm_init_0)
        (JR/fset this :view (ViewWrapper/jnew_1 @l_view))
        (JR/fset this :totalOnDraws 0)))
(JR/signature 'AndroidGameStatistics :jm_initView_1 "Landroid/view/View;" 'jm_initView_1)

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (JR/fget this :view) :jm_postInvalidate_0)))

    
(defn jm_nextOnDraw_0 [this]
  (let []
        (JR/finc this :totalOnDraws 1 :long false)))

    
(defn jm_toStringArray_0 [this]
  (let [ l_stringArray (volatile! nil) l_index (volatile! nil) l_totalTime (volatile! nil)]
        (vreset! l_stringArray (JR/invoke-super 'BaseGameStatistics this :jm_toStringArray_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_stringArray)) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :ANDROID_STRING_ARRAY) @l_index (JR/aget* @l_stringArray @l_index))))
        (vreset! l_totalTime (JR/invoke (JR/invoke this :jm_getTimeDelayHelper_0) :jm_getElapsed_1 (JR/fget (JR/fget this :gameTickTimeDelayHelper) :startTime)))
        (vreset! l_totalTime (JR/ldiv @l_totalTime 10000))
        (JR/aset* (JR/fget this :ANDROID_STRING_ARRAY) 10 (JR/fget this :TOTAL_ONDRAWS))
        (JR/aset* (JR/fget this :ANDROID_STRING_ARRAY) 11 (JR/s (JR/fget this :totalOnDraws)))
        (JR/aset* (JR/fget this :ANDROID_STRING_ARRAY) 12 (JR/fget this :ONDRAWS_RATE))
        (JR/aset* (JR/fget this :ANDROID_STRING_ARRAY) 13 (JR/s (JR/ldiv (JR/fget this :totalOnDraws) @l_totalTime)))
        (JR/fget this :ANDROID_STRING_ARRAY)))

    
(defn jm_toString_0 [this]
  (let [ l_totalTime (volatile! nil) l_stringBuffer (volatile! nil) l_drawsOverTime (volatile! nil)]
        (vreset! l_totalTime (JR/invoke (JR/invoke this :jm_getTimeDelayHelper_0) :jm_getElapsed_1 (JR/fget (JR/fget this :gameTickTimeDelayHelper) :startTime)))
        (vreset! l_totalTime (JR/ldiv @l_totalTime 1000))
        (if (> @l_totalTime 0)
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke-super 'BaseGameStatistics this :jm_toStringAt_1 @l_totalTime))
            (if (> (JR/fget this :totalOnDraws) 0)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :TOTAL_ONDRAWS))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/s (JR/fget this :totalOnDraws)))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :ONDRAWS_RATE))
                (vreset! l_drawsOverTime (JR/s (JR/ldiv (JR/fget this :totalOnDraws) @l_totalTime)))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_drawsOverTime)))
            (JR/to-string-of @l_stringBuffer))
            (do
            (JR/fget this :NOT)))))



