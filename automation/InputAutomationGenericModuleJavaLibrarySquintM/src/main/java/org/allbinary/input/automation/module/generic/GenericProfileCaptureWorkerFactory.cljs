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

(ns GenericProfileCaptureWorkerFactory (:require-macros [JR]))

(JR/register 'GenericProfileCaptureWorkerFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GenericProfileCaptureWorkerFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [p_genericProfile]
  (let [this nil l_genericProfile (volatile! p_genericProfile) l_vector (volatile! nil) l_size (volatile! nil) l_genericProfileDataWorkerType (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_vector (JR/invoke @l_genericProfile :jm_getGenericProfileDataWorkerTypeVector_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_genericProfileDataWorkerType (JR/invoke @l_vector :jm_get_1 @l_index))
            (if (JR/eq @l_genericProfileDataWorkerType (JR/sget 'GenericProfileDataWorkerType "SCREEN_CAPTURE"))
                (do
                (JR/jreturn (ScreenCaptureImagesWorker/jnew_0)))
                (if (JR/eq @l_genericProfileDataWorkerType (JR/sget 'GenericProfileDataWorkerType "SAVED_CAPTURE"))
                (do
                (JR/jreturn (SavedCaptureImagesWorker/jnew_1 @l_genericProfileDataWorkerType)))))))
        (JR/jthrow (JR/jvm-new java.lang.Exception "No CaptureWorkerInterface specified in GenericProfile")))))



