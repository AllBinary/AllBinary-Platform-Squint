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
;; package org.allbinary

(ns DisposalUtil (:require-macros [JR]))

(JR/register 'DisposalUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (DisposalUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'DisposalUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (DisposalUtil/jstatic_instance)))

    
(defn jm_disposeImage_1 [this p_image]
  (let [ l_image (volatile! p_image) l_mutableImage (volatile! nil)](JR/method
        (if (nil? @l_image)
            (do
            (JR/jreturn)))
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_mutableImage @l_image)
            (JR/invoke this :jm_disposeResource_1 (JR/invoke @l_mutableImage :jm_getImage_0)))
            (do
            nil)))))
(JR/signature 'DisposalUtil :jm_disposeImage_1 "Ljavax/microedition/lcdui/Image;" 'jm_disposeImage_1)

    
(defn jm_disposeResource_1 [this p_resource]
  (let [ l_resource (volatile! p_resource)]
        (if (not (JR/invoke @l_resource :jm_isDisposed_0))
            (do
            (JR/println* (JR/fget (JR/fget this :commonStrings) :CLOSE))
            (JR/invoke @l_resource :jm_dispose_0)))))
(JR/signature 'DisposalUtil :jm_disposeResource_1 "Lorg/eclipse/swt/graphics/Resource;" 'jm_disposeResource_1)



