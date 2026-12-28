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
;; package org.allbinary.input.automation.module.generic

(ns SavedCaptureImagesWorker (:require-macros [JR]))

(JR/register 'SavedCaptureImagesWorker 'BasicEventHandler '[CaptureWorkerInterface])

(def jsv_index (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_index [] (JR/ensure-init jclinit-state jclinit) @jsv_index)
(defn jstatic_set_index [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_index v))

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :running false)
  (JR/fdefault this :screenScavangerRobot nil)
  (JR/fdefault this :savedCaptureGenericProfileDataWorkerType nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_savedCaptureGenericProfileDataWorkerType]
  (let [ l_savedCaptureGenericProfileDataWorkerType p_savedCaptureGenericProfileDataWorkerType]
    (BasicEventHandler/jinit_0 this) (jinitfields this)
        (JR/fset this :savedCaptureGenericProfileDataWorkerType l_savedCaptureGenericProfileDataWorkerType)
        (JR/fset this :screenScavangerRobot (ScreenScavangerRobot/jnew_0))
        (SavedCaptureImagesWorker/jstatic_set_index (JR/scall 'ProcessingFrameIndexFactory :jm_next_0)))
  this)

(defn jnew_1 [p_savedCaptureGenericProfileDataWorkerType ]
  (let [o (JR/alloc 'SavedCaptureImagesWorker)] (jinit_1 o p_savedCaptureGenericProfileDataWorkerType) o))

    
(defn jm_setThread_1 [this p_thread]
  (let [ l_thread p_thread]
        nil))
(JR/signature 'SavedCaptureImagesWorker :jm_setThread_1 "Ljava/lang/Thread;" 'jm_setThread_1)

    
(defn jm_isRunning_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/fget this :running))))))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running p_running]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :running l_running))))
(JR/signature 'SavedCaptureImagesWorker :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_run_0 [this]
  (let [ l_timeHelper (volatile! nil) l_frame (volatile! nil) l_filePathStringBuffer (volatile! nil) l_filePath (volatile! nil) l_file (volatile! nil) l_bufferedImage (volatile! nil) l_capturedImageEvent (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :RUN))
            (JR/invoke this :jm_setRunning_1 true)
            (vreset! l_timeHelper (TimeDelayHelper/jnew_1 1000))
            (JR/jwhile false false (JR/invoke this :jm_isRunning_0)
                (JR/invoke @l_timeHelper :jm_setStartTimeTNT_0)
                (vreset! l_frame (long (SavedCaptureImagesWorker/jstatic_index)))
                (vreset! l_filePathStringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/invoke (JR/fget this :savedCaptureGenericProfileDataWorkerType) :jm_getPath_0))
                (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/scall 'LongUtil :jm_fillIn_1 (JR/to-string-of @l_frame)))
                (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/invoke (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :JPG) :jm_getExtension_0))
                (vreset! l_filePath (JR/to-string-of @l_filePathStringBuffer))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Loading Image File Path: ") (JR/s @l_filePath)) this (JR/fget (JR/fget this :commonStrings) :RUN))
                (vreset! l_file (JR/jvm-new java.io.File @l_filePath))
                (if (JR/invoke @l_file :jm_isFile_0)
                    (do
                    (vreset! l_bufferedImage (javax.imageio.ImageIO/read @l_file))
                    (JR/ginc (fn [] (SavedCaptureImagesWorker/jstatic_index)) (fn [v] (SavedCaptureImagesWorker/jstatic_set_index v)) 1 :long false)
                    (JR/invoke (JR/scall 'CapturedBufferedImagesCacheSingleton :jm_getInstance_0) :jm_add_1 (BufferedImageFrameCacheable/jnew_2 @l_bufferedImage @l_frame))
                    (vreset! l_capturedImageEvent (CapturedImageWorkerResultsEvent/jnew_3 this @l_frame @l_bufferedImage))
                    (JR/invoke this :jm_fireEvent_1 @l_capturedImageEvent))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Could Not Load File: ") (JR/s @l_filePath)) this (JR/fget (JR/fget this :commonStrings) :RUN))))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :ELAPSED)) (JR/s (JR/invoke @l_timeHelper :jm_getElapsedTNT_0))) this (JR/fget (JR/fget this :commonStrings) :RUN))
                (JR/invoke this :jm_setRunning_1 false))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this (JR/fget (JR/fget this :commonStrings) :RUN)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :RUN) @l_e)) :else (throw jt)))))))



