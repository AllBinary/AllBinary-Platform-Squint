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
;; package org.allbinary.media.graphics.geography.map.topview

(ns BasicTopViewGeographicMapStrings (:require-macros [JR]))

(JR/register 'BasicTopViewGeographicMapStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BasicTopViewGeographicMapStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :DEFAULT nil)
  (JR/fdefault this :OTHER nil)
  (JR/fdefault this :WALL nil)
  (JR/fdefault this :OFF_MAP nil)
  (JR/fdefault this :FLOOR nil)
  (JR/fdefault this :DOOR nil)
  (JR/fdefault this :STAIRS_UP nil)
  (JR/fdefault this :STAIRS_DOWN nil)
    (JR/fset this :DEFAULT "Default")
    (JR/fset this :OTHER "Other")
    (JR/fset this :WALL "Wall")
    (JR/fset this :OFF_MAP "OffMap")
    (JR/fset this :FLOOR "Floor")
    (JR/fset this :DOOR "Door")
    (JR/fset this :STAIRS_UP "StairsUp")
    (JR/fset this :STAIRS_DOWN "StairsDown")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BasicTopViewGeographicMapStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BasicTopViewGeographicMapStrings/jstatic_instance)))



