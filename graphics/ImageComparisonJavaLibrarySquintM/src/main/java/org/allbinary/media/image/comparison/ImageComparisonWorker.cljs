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
;; package org.allbinary.media.image.comparison

(ns ImageComparisonWorker (:require-macros [JR]))

(JR/register 'ImageComparisonWorker 'BasicEventHandler '[CapturedImageWorkerResultsListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :bufferedImageVector nil)
  (JR/fdefault this :imageComparatorConstraintsInterface nil)
  (JR/fdefault this :imageComparator nil)
  (JR/fdefault this :running false)
  (JR/fdefault this :index2 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :bufferedImageVector (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_1 [this p_imageComparatorConstraintsInterface]
  (let [ l_imageComparatorConstraintsInterface p_imageComparatorConstraintsInterface]
    (BasicEventHandler/jinit_0 this) (jinitfields this)
        (JR/fset this :imageComparatorConstraintsInterface l_imageComparatorConstraintsInterface)
        (JR/fset this :imageComparator (ImageComparator/jnew_1 l_imageComparatorConstraintsInterface)))
  this)

(defn jnew_1 [p_imageComparatorConstraintsInterface ]
  (let [o (JR/alloc 'ImageComparisonWorker)] (jinit_1 o p_imageComparatorConstraintsInterface) o))

    
(defn jm_isRunning_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/fget this :running))))))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running p_running]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :running l_running))))
(JR/signature 'ImageComparisonWorker :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_onCaptureEvent_1 [this p_capturedImageWorkerResultsEvent]
  (let [ l_capturedImageWorkerResultsEvent p_capturedImageWorkerResultsEvent]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :bufferedImageVector) :jm_add_1 l_capturedImageWorkerResultsEvent)
            (if (> (JR/invoke (JR/fget this :bufferedImageVector) :jm_size_0) 1)
                (do
                (JR/invoke this :jm_run_0))))))
(JR/signature 'ImageComparisonWorker :jm_onCaptureEvent_1 "Lorg/allbinary/input/media/image/capture/CapturedImageWorkerResultsEvent;" 'jm_onCaptureEvent_1)

    
(defn jm_onEvent_1 [this p_allBinaryEventObject]
  (let [ l_allBinaryEventObject p_allBinaryEventObject]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke this :jm_onCaptureEvent_1 l_allBinaryEventObject))))
(JR/signature 'ImageComparisonWorker :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_run_0 [this]
  (let [ l_timeHelper (volatile! nil) l_capturedImageWorkerResultsEvent (volatile! nil) l_imageComparisonResult (volatile! nil) l_frame (volatile! nil) l_imageComparisonResultFrameCacheable (volatile! nil) l_message (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :RUN))
            (JR/invoke this :jm_setRunning_1 true)
            (vreset! l_timeHelper (TimeDelayHelper/jnew_1 1000))
            (JR/invoke @l_timeHelper :jm_setStartTimeTNT_0)
            (if (JR/invoke (JR/fget this :imageComparatorConstraintsInterface) :jm_isFrameAllowed_1 (JR/fget this :index2))
                (do
                (vreset! l_capturedImageWorkerResultsEvent (JR/anew "Object" 1 2))
                (JR/aset* @l_capturedImageWorkerResultsEvent 0 (JR/invoke (JR/fget this :bufferedImageVector) :jm_get_1 0))
                (JR/aset* @l_capturedImageWorkerResultsEvent 1 (JR/invoke (JR/fget this :bufferedImageVector) :jm_get_1 1))
                (if (and (JR/invoke (JR/fget this :imageComparatorConstraintsInterface) :jm_isImageValid_1 (JR/invoke (JR/aget* @l_capturedImageWorkerResultsEvent 0) :jm_getBufferedImage_0)) (JR/invoke (JR/fget this :imageComparatorConstraintsInterface) :jm_isImageValid_1 (JR/invoke (JR/aget* @l_capturedImageWorkerResultsEvent 1) :jm_getBufferedImage_0)))
                    (do
                    (vreset! l_imageComparisonResult (JR/invoke (JR/fget this :imageComparator) :jm_compare_5 (JR/invoke (JR/aget* @l_capturedImageWorkerResultsEvent 0) :jm_getBufferedImage_0) (JR/invoke (JR/aget* @l_capturedImageWorkerResultsEvent 1) :jm_getBufferedImage_0) (JR/invoke (JR/aget* @l_capturedImageWorkerResultsEvent 0) :jm_getFrame_0) (JR/invoke (JR/aget* @l_capturedImageWorkerResultsEvent 1) :jm_getFrame_0) 0))
                    (vreset! l_frame (JR/invoke (JR/aget* @l_capturedImageWorkerResultsEvent 1) :jm_getFrame_0))
                    (vreset! l_imageComparisonResultFrameCacheable (ImageComparisonResultFrameCacheable/jnew_2 @l_imageComparisonResult @l_frame))
                    (JR/invoke (JR/scall 'ImageComparisonResultCacheSingleton :jm_getInstance_0) :jm_add_1 @l_imageComparisonResultFrameCacheable)
                    (JR/invoke this :jm_fireEvent_1 (ImageComparisonResultsEvent/jnew_2 this @l_imageComparisonResult))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Image Comparison Result: ") :jm_append_1 (JR/to-string-of @l_imageComparisonResult)) :jm_append_1 " for frame: ") :jm_appendlong_1 @l_frame)) this (JR/fget (JR/fget this :commonStrings) :RUN)))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "An Image Was Not Valid: Image Worker Event Processing terminated" this (JR/fget (JR/fget this :commonStrings) :RUN))))))
            (JR/invoke (JR/fget this :bufferedImageVector) :jm_remove_1 0)
            (JR/finc this :index2 1 :int false)
            (vreset! l_message (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Frame: ") :jm_appendint_1 (JR/fget this :index2)) :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :ELAPSED)) :jm_appendlong_1 (JR/invoke @l_timeHelper :jm_getElapsedTNT_0))))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_message this (JR/fget (JR/fget this :commonStrings) :RUN))
            (JR/invoke this :jm_setRunning_1 false)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this (JR/fget (JR/fget this :commonStrings) :RUN)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :RUN) @l_e)) :else (throw jt)))))))



