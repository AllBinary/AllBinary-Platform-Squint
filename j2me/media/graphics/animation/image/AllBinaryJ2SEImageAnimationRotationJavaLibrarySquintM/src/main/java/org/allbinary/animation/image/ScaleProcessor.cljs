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
;; package org.allbinary.animation.image

(ns ScaleProcessor (:require-macros [JR]))

(JR/register 'ScaleProcessor 'ScaleBaseProcessor '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (ScaleProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :imageScaleUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :imageScaleUtil (JR/scall 'ImageScaleUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (ScaleBaseProcessor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ScaleProcessor)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ScaleProcessor/jstatic_instanceC)))

    
(defn jm_update_8 [this p_originalImage p_originalImageArray p_ximageToShowArray p_unused p_scaleX p_scaleY p_maxScaleX p_maxScaleY]
  (let [ l_originalImage (volatile! p_originalImage) l_originalImageArray (volatile! p_originalImageArray) l_ximageToShowArray (volatile! p_ximageToShowArray) l_unused (volatile! p_unused) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_maxScaleX (volatile! p_maxScaleX) l_maxScaleY (volatile! p_maxScaleY) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :imageScaleUtil) :jm_scale2_8 @l_originalImage @l_originalImageArray @l_ximageToShowArray @l_unused @l_scaleX @l_scaleY @l_maxScaleX @l_maxScaleY))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :UPDATE) @l_e)) :else (throw jt)))))))
(JR/signature 'ScaleProcessor :jm_update_8 "Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;IFFFF" 'jm_update_8)



