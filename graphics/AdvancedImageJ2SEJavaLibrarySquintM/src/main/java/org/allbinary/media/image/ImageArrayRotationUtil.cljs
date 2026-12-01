;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.media.image

(ns ImageArrayRotationUtil (:require-macros [JR]))

(JR/register 'ImageArrayRotationUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageArrayRotationUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :TOTAL_ANGLE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :TOTAL_ANGLE "totalAngle: ")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ImageArrayRotationUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageArrayRotationUtil/jstatic_instance)))

    
(defn jm_process_3 [this p_imageProcessorInput p_input p_visitor]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput) l_input (volatile! p_input) l_visitor (volatile! p_visitor) l_totalAngle (volatile! nil) l_generatedBufferedImage (volatile! nil) l_bufferedImageArray (volatile! nil) l_index (volatile! nil)]
        (vreset! l_totalAngle nil)
        (if (JR/eq @l_input (JR/fget (JR/fget this :commonStrings) :UP))
            (do
            (vreset! l_totalAngle (JR/s (int (JR/unchecked-negate (JR/c2i 90))))))
            (if (JR/eq @l_input (JR/fget (JR/fget this :commonStrings) :DOWN))
            (do
            (vreset! l_totalAngle (JR/s 90)))
            (do
            (vreset! l_totalAngle (JR/s @l_input)))))
        (vreset! l_generatedBufferedImage nil)
        (vreset! l_bufferedImageArray (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageArray)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :TOTAL_ANGLE)) (JR/s @l_totalAngle)) this (JR/fget (JR/fget this :commonStrings) :RUN))
            (vreset! l_generatedBufferedImage (JR/invoke (JR/scall 'ImageJ2SERotationUtil :jm_getInstance_0) :jm_getRotatedImage_2 (JR/aget* @l_bufferedImageArray @l_index) (JR/invoke @l_totalAngle :jm_intValue_0)))
            (JR/invoke @l_visitor :jm_visit_3 @l_generatedBufferedImage @l_input @l_index)))))
(JR/signature 'ImageArrayRotationUtil :jm_process_3 "Lorg/allbinary/media/image/ImageProcessorInput;Ljava/lang/String;Lorg/allbinary/media/image/ImageProcessedVisitor;" 'jm_process_3)



