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
;; package org.allbinary.input.automation.module

(ns TestInputAutomationWorker (:require-macros [JR]))

(JR/register 'TestInputAutomationWorker nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :captureWorker nil)
  (JR/fdefault this :imageComparisonWorker nil)
  (JR/fdefault this :motionRectanglesWorker nil)
  (JR/fdefault this :changedPixelsImageComparisonResultsWorker nil)
  (JR/fdefault this :saveMotionRectanglesAsImagesWorker nil)
  (JR/fdefault this :moveMouseToFirstMotionRectanglesResultsWorker nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :captureWorker (ScreenCaptureImagesWorker/jnew_0))
        (JR/fset this :changedPixelsImageComparisonResultsWorker (SaveImageComparisonWorker/jnew_0))
        (JR/fset this :saveMotionRectanglesAsImagesWorker (SaveMotionRectanglesResultsWorker/jnew_0))
        (JR/fset this :moveMouseToFirstMotionRectanglesResultsWorker (TestInputForMotionRectanglesResultsWorker/jnew_0))
        (JR/invoke (JR/fget this :motionRectanglesWorker) :jm_addListenerInterface_1 (JR/fget this :saveMotionRectanglesAsImagesWorker))
        (JR/invoke (JR/fget this :motionRectanglesWorker) :jm_addListenerInterface_1 (JR/fget this :moveMouseToFirstMotionRectanglesResultsWorker))
        (JR/invoke (JR/fget this :imageComparisonWorker) :jm_addListenerInterface_1 (JR/fget this :changedPixelsImageComparisonResultsWorker))
        (JR/invoke (JR/fget this :imageComparisonWorker) :jm_addListenerInterface_1 (JR/fget this :motionRectanglesWorker))
        (JR/invoke (JR/fget this :captureWorker) :jm_addListenerInterface_1 (JR/fget this :imageComparisonWorker)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TestInputAutomationWorker)] (jinit_0 o) o))



