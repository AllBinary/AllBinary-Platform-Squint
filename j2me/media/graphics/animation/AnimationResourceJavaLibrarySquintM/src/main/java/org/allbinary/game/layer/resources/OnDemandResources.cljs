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
;; package org.allbinary.game.layer.resources

(ns OnDemandResources (:require-macros [JR]))

(JR/register 'OnDemandResources nil '[])

(def jsv_NULL_ON_DEMAND_RESOURCES (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_ON_DEMAND_RESOURCES [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_ON_DEMAND_RESOURCES)
(defn jstatic_set_NULL_ON_DEMAND_RESOURCES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_ON_DEMAND_RESOURCES v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_ON_DEMAND_RESOURCES (OnDemandResources/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OnDemandResources)] (jinit_0 o) o))

    
(defn jm_waitFor_0 [this]
  (let []
        nil))

    
(defn jm_init_0 [this]
  (let []
        nil))

    
(defn jm_initAt_5 [this p_imageCache p_resourceAnimationInterfaceFactoryInterfaceFactory p_portion p_loadingString p_index]
  (let [ l_imageCache p_imageCache l_resourceAnimationInterfaceFactoryInterfaceFactory p_resourceAnimationInterfaceFactoryInterfaceFactory l_portion p_portion l_loadingString p_loadingString l_index p_index]
        0))
(JR/signature 'OnDemandResources :jm_initAt_5 "Lorg/allbinary/image/ImageCache;Lorg/allbinary/animation/resource/BaseResourceAnimationInterfaceFactoryInterfaceFactory;ILjava/lang/String;I" 'jm_initAt_5)



