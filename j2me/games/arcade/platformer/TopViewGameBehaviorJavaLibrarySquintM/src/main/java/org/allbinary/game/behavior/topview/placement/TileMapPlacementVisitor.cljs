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
;; package org.allbinary.game.behavior.topview.placement

(ns TileMapPlacementVisitor (:require-macros [JR]))

(JR/register 'TileMapPlacementVisitor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TileMapPlacementVisitor)] (jinit_0 o) o))

    
(defn jm_visit_2 [this p_lastMap p_mapData]
  (let [ l_lastMap (volatile! p_lastMap) l_mapData (volatile! p_mapData)]
        nil))
(JR/signature 'TileMapPlacementVisitor :jm_visit_2 "Lorg/mapeditor/core/TiledMap;[[I" 'jm_visit_2)



