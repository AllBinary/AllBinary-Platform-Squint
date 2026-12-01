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
;; package org.allbinary.image.opengles

(ns OpenGLESImageExclusionUtil (:require-macros [JR]))

(JR/register 'OpenGLESImageExclusionUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLESImageExclusionUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :EXCLUSION nil)
  (JR/fdefault this :list nil)
    (JR/fset this :EXCLUSION "font")
    (JR/fset this :list (BasicArrayListD/jnew_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLESImageExclusionUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLESImageExclusionUtil)] (jinit_0 o) o))

    
(defn jm_isCustomScaling_1 [this p_image]
  (let [ l_image (volatile! p_image) l_imageName (volatile! nil) l_isNormalScaling (volatile! nil) l_size (volatile! nil) l_name (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_imageName (JR/invoke @l_image :jm_getName_0))
        (vreset! l_isNormalScaling (or (== (JR/invoke (JR/fget this :list) :jm_size_0) 0) (JR/invoke @l_imageName :jm_startsWith_1 (JR/fget this :EXCLUSION))))
        (if @l_isNormalScaling
            (do
            (JR/jreturn false))
            (do
            (vreset! l_size (JR/invoke (JR/fget this :list) :jm_size_0))
            (vreset! l_name nil)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_name (JR/invoke (JR/fget this :list) :jm_get_1 @l_index))
                (if (JR/invoke @l_imageName :jm_startsWith_1 @l_name)
                    (do
                    (vreset! l_isNormalScaling true)))))))
        (if @l_isNormalScaling
            (do
            false)
            (do
            true)))))
(JR/signature 'OpenGLESImageExclusionUtil :jm_isCustomScaling_1 "Ljavax/microedition/lcdui/Image;" 'jm_isCustomScaling_1)



