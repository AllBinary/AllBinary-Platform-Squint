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

(ns CapturedImageWorkerResultsEvent (:require-macros [JR]))

(JR/register 'CapturedImageWorkerResultsEvent 'AllBinaryEventObject '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :frame nil)
  (JR/fdefault this :bufferedImage nil)
  this)

    
(defn jinit_3 [this p_anyType p_frame p_bufferedImage]
  (let [ l_anyType (volatile! p_anyType) l_frame (volatile! p_frame) l_bufferedImage (volatile! p_bufferedImage)]
        (AllBinaryEventObject/jinit_1 this @l_anyType) (jinitfields this)
        (JR/fset this :frame @l_frame)
        (JR/invoke this :jm_setBufferedImage_1 @l_bufferedImage))
  this)

(defn jnew_3 [p_anyType p_frame p_bufferedImage ]
  (let [o (JR/alloc 'CapturedImageWorkerResultsEvent)] (jinit_3 o p_anyType p_frame p_bufferedImage) o))

    
(defn jm_getBufferedImage_0 [this]
  (let []
        (JR/fget this :bufferedImage)))

    
(defn jm_setBufferedImage_1 [this p_bufferedImage]
  (let [ l_bufferedImage (volatile! p_bufferedImage)]
        (JR/fset this :bufferedImage @l_bufferedImage)))
(JR/signature 'CapturedImageWorkerResultsEvent :jm_setBufferedImage_1 "Ljava/awt/image/BufferedImage;" 'jm_setBufferedImage_1)

    
(defn jm_getFrame_0 [this]
  (let []
        (JR/fget this :frame)))



