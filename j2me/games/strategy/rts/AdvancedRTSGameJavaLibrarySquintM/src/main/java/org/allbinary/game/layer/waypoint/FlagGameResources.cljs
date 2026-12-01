;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.layer.waypoint

(ns FlagGameResources (:require-macros [JR]))

(JR/register 'FlagGameResources 'BasicGameResources '[])

(def jsv_ICON (atom nil))
(def jsv_BUILD (atom nil))
(def jsv_DESTROY (atom nil))
(def jsv_ICON_BUILD (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ICON [] (JR/ensure-init jclinit-state jclinit) @jsv_ICON)
(defn jstatic_set_ICON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ICON v))
(defn jstatic_BUILD [] (JR/ensure-init jclinit-state jclinit) @jsv_BUILD)
(defn jstatic_set_BUILD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BUILD v))
(defn jstatic_DESTROY [] (JR/ensure-init jclinit-state jclinit) @jsv_DESTROY)
(defn jstatic_set_DESTROY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DESTROY v))
(defn jstatic_ICON_BUILD [] (JR/ensure-init jclinit-state jclinit) @jsv_ICON_BUILD)
(defn jstatic_set_ICON_BUILD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ICON_BUILD v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ICON "_icon")
    (reset! jsv_BUILD "_build")
    (reset! jsv_DESTROY "_destroy")
    (reset! jsv_ICON_BUILD (str (JR/s "_icon") (JR/s (FlagGameResources/jstatic_BUILD))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :RESOURCE_ICON_ANIMATION nil)
  (JR/fdefault this :RESOURCE_ICON_BUILD nil)
  (JR/fdefault this :RESOURCE_ICON nil)
  (JR/fdefault this :ICON_SIZE nil)
    (JR/fset this :NAME (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :RESOURCE_ICON_ANIMATION (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :RESOURCE_ICON_BUILD (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :RESOURCE_ICON (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :ICON_SIZE "_64_by_64.png")
  this)

    
(defn jinit_0 [this]
  (let []
    (BasicGameResources/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FlagGameResources)] (jinit_0 o) o))

    
(defn jm_append_2 [this p_ROOT p_sizeString]
  (let [ l_ROOT (volatile! p_ROOT) l_sizeString (volatile! p_sizeString) l_string (volatile! nil)]
        (JR/invoke-super 'BasicGameResources this :jm_append_2 @l_ROOT @l_sizeString)
        (vreset! l_string (JR/invoke (JR/scall 'GameGraphicsResourceUtil :jm_getInstance_0) :jm_getName_0))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_delete_2 0 (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_length_0))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 @l_ROOT)
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 (FlagGameResources/jstatic_DESTROY))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 @l_string)
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 @l_sizeString)
        (JR/fset this :RESOURCE_DESTROY (JR/to-string-of (JR/sget 'BasicGameResources "stringBuffer")))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_delete_2 0 (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_length_0))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 (FlagGameResources/jstatic_ICON))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 @l_ROOT)
        (JR/fset this :RESOURCE_ICON_ANIMATION (JR/to-string-of (JR/sget 'BasicGameResources "stringBuffer")))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_delete_2 0 (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_length_0))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 @l_ROOT)
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 (FlagGameResources/jstatic_ICON))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 @l_string)
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 (JR/fget this :ICON_SIZE))
        (JR/fset this :RESOURCE_ICON (JR/to-string-of (JR/sget 'BasicGameResources "stringBuffer")))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_delete_2 0 (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_length_0))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 @l_ROOT)
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 (FlagGameResources/jstatic_ICON_BUILD))
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 @l_string)
        (JR/invoke (JR/sget 'BasicGameResources "stringBuffer") :jm_append_1 (JR/fget this :ICON_SIZE))
        (JR/fset this :RESOURCE_ICON_BUILD (JR/to-string-of (JR/sget 'BasicGameResources "stringBuffer")))))
(JR/signature 'FlagGameResources :jm_append_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_append_2)



