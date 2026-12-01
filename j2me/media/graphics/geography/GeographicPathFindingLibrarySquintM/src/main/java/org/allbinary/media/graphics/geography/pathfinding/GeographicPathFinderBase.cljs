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
;; package org.allbinary.media.graphics.geography.pathfinding

(ns GeographicPathFinderBase (:require-macros [JR]))

(JR/register 'GeographicPathFinderBase nil '[])

(def jsv_NULL_GEOGRAPHIC_PATH_FINDER_BASE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_GEOGRAPHIC_PATH_FINDER_BASE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_GEOGRAPHIC_PATH_FINDER_BASE)
(defn jstatic_set_NULL_GEOGRAPHIC_PATH_FINDER_BASE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_GEOGRAPHIC_PATH_FINDER_BASE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_GEOGRAPHIC_PATH_FINDER_BASE (GeographicPathFinderBase/jnew_0))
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
  (let [o (JR/alloc 'GeographicPathFinderBase)] (jinit_0 o) o))

    
(defn jm_searchTotalPath_3 [this p_startPathFindingNodeList p_endPathFindingNodeList p_totalPaths]
  (let [ l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList) l_totalPaths (volatile! p_totalPaths)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'GeographicPathFinderBase :jm_searchTotalPath_3 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;I" 'jm_searchTotalPath_3)

    
(defn jm_searchTotalPathN_4 [this p_startPathFindingNodeList p_endPathFindingNodeList p_totalPaths p_multipassState]
  (let [ l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList) l_totalPaths (volatile! p_totalPaths) l_multipassState (volatile! p_multipassState)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'GeographicPathFinderBase :jm_searchTotalPathN_4 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;ILorg/allbinary/media/graphics/geography/pathfinding/MultipassState;" 'jm_searchTotalPathN_4)



