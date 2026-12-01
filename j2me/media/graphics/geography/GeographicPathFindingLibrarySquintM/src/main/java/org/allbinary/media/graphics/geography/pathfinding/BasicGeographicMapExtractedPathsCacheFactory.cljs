;; Generated Code Do Not Modify
;; package org.allbinary.media.graphics.geography.pathfinding

(ns BasicGeographicMapExtractedPathsCacheFactory (:require-macros [JR]))

(JR/register 'BasicGeographicMapExtractedPathsCacheFactory 'BaseBasicArrayListCache '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BasicGeographicMapExtractedPathsCacheFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :maxConcurrentPaths 0)
  (JR/fdefault this :maxPaths 0)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BasicGeographicMapExtractedPathsCacheFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (BaseBasicArrayListCache/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicGeographicMapExtractedPathsCacheFactory)] (jinit_0 o) o))

    
(defn jm_init_2 [this p_maxConcurrentPaths p_maxPaths]
  (let [ l_maxConcurrentPaths (volatile! p_maxConcurrentPaths) l_maxPaths (volatile! p_maxPaths) l_index (volatile! nil)]
        (if (not (== @l_maxConcurrentPaths (JR/fget this :maxConcurrentPaths)))
            (do
            (do (vreset! l_index @l_maxConcurrentPaths)
                (JR/jfor false false (>= @l_index (JR/fget this :maxConcurrentPaths)) (do (JR/vinc l_index -1 :int false))
                (JR/invoke (JR/fget this :list) :jm_add_1 (BasicArrayListS/jnew_1 @l_maxPaths))))
            (JR/fset this :maxConcurrentPaths @l_maxConcurrentPaths)))
        (JR/fset this :maxPaths @l_maxPaths)))
(JR/signature 'BasicGeographicMapExtractedPathsCacheFactory :jm_init_2 "II" 'jm_init_2)

    
(defn jm_getPaths_0 [this]
  (let []
        (if (> (JR/invoke (JR/fget this :list) :jm_size_0) 0)
            (do
            (JR/invoke (JR/fget this :list) :jm_removeAt_1 0))
            (do
            (BasicArrayListS/jnew_1 (JR/fget this :maxPaths))))))

    
(defn jm_release_1 [this p_list]
  (let [ l_list (volatile! p_list) l_index (volatile! nil)]
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (JR/invoke (JR/scall 'BasicGeographicMapExtractedPathCacheFactory :jm_getInstance_0) :jm_release_1 (JR/invoke @l_list :jm_get_1 @l_index))))
        (JR/invoke @l_list :jm_clear_0)
        (JR/invoke (JR/fget this :list) :jm_add_1 @l_list)))
(JR/signature 'BasicGeographicMapExtractedPathsCacheFactory :jm_release_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_release_1)



