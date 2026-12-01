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

(ns CanvasTrimUtil (:require-macros [JR]))

(JR/register 'CanvasTrimUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (CanvasTrimUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :stringUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CanvasTrimUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CanvasTrimUtil/jstatic_instance)))

    
(defn jm_process_6 [this p_imageProcessorInput p_cutCanvasFromLeftReduction p_cutCanvasFromTopReduction p_cutCanvasFromRightReduction p_cutCanvasFromBottomReduction p_visitor]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput) l_cutCanvasFromLeftReduction (volatile! p_cutCanvasFromLeftReduction) l_cutCanvasFromTopReduction (volatile! p_cutCanvasFromTopReduction) l_cutCanvasFromRightReduction (volatile! p_cutCanvasFromRightReduction) l_cutCanvasFromBottomReduction (volatile! p_cutCanvasFromBottomReduction) l_visitor (volatile! p_visitor) l_bufferedImageArray (volatile! nil) l_subBufferedImageArray (volatile! nil) l_size (volatile! nil) l_bufferedImage (volatile! nil) l_index (volatile! nil)]
        (vreset! l_bufferedImageArray (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0))
        (vreset! l_subBufferedImageArray (JR/anew "Object" 1 (JR/alen @l_bufferedImageArray)))
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (vreset! l_bufferedImage nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray @l_index))
            (JR/aset* @l_subBufferedImageArray @l_index (JR/invoke @l_bufferedImage :jm_getSubimage_4 @l_cutCanvasFromLeftReduction @l_cutCanvasFromTopReduction (- (- (JR/invoke @l_bufferedImage :jm_getWidth_0) @l_cutCanvasFromLeftReduction) @l_cutCanvasFromRightReduction) (- (- (JR/invoke @l_bufferedImage :jm_getHeight_0) @l_cutCanvasFromTopReduction) @l_cutCanvasFromBottomReduction)))
            (JR/invoke @l_visitor :jm_visit_3 (JR/aget* @l_subBufferedImageArray @l_index) (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING) @l_index)))))
(JR/signature 'CanvasTrimUtil :jm_process_6 "Lorg/allbinary/media/image/ImageProcessorInput;IIIILorg/allbinary/media/image/ImageProcessedVisitor;" 'jm_process_6)



