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
;; package org.allbinary.input.media.image.capture

(ns ScreenScavangerRobot (:require-macros [JR]))

(JR/register 'ScreenScavangerRobot nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ScreenScavangerRobot)] (jinit_0 o) o))

    
(defn jm_getScreenAsBufferedImages_0 [this]
  (let [ l_dimScreenSize (volatile! nil) l_rectScreenSize (volatile! nil) l_robotHashtable (volatile! nil) l_bufferedImageArray (volatile! nil) l_index (volatile! nil) l_inputRobotInterface (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getScreenAsBufferedImages")
        (vreset! l_dimScreenSize (JR/invoke (java.awt.Toolkit/getDefaultToolkit) :jm_getScreenSize_0))
        (vreset! l_rectScreenSize (JR/jvm-new java.awt.Rectangle @l_dimScreenSize))
        (vreset! l_robotHashtable (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_get_0))
        (vreset! l_bufferedImageArray (JR/anew "Object" 1 1))
        (vreset! l_index 0)
        (vreset! l_inputRobotInterface (JR/invoke @l_robotHashtable :jm_get_1 "Java Robot"))
        (JR/aset* @l_bufferedImageArray @l_index (JR/invoke @l_inputRobotInterface :jm_createScreenCapture_1 @l_rectScreenSize))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Finish" this "getScreenAsBufferedImages")
        @l_bufferedImageArray))



