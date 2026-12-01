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
;; package org.allbinary.business.init

(ns WeblisketFinder (:require-macros [JR]))

(JR/register 'WeblisketFinder nil '[])

(def jsv_instance (atom nil))
(def jsv_KEY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))
(defn jstatic_KEY [] (JR/ensure-init jclinit-state jclinit) @jsv_KEY)
(defn jstatic_set_KEY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_KEY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (WeblisketFinder/jnew_0))
    (reset! jsv_KEY "installerdata.dat")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :subDirectory nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :subDirectory (JR/scall 'SubDirectory :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (WeblisketFinder/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'WeblisketFinder)] (jinit_0 o) o))

    
(defn jm_findAll_1 [this p_path]
  (let [ l_path (volatile! p_path) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "findAll")
            (JR/jreturn (JR/invoke (JR/fget this :subDirectory) :jm_search_2 (WeblisketFinder/jstatic_KEY) (JR/scall 'AbFile :jm_createAbFile_1 @l_path))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "findAll" @l_e)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "findAll" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'WeblisketFinder :jm_findAll_1 "Ljava/lang/String;" 'jm_findAll_1)

    
(defn jm_getInstallationPath_1 [this p_file]
  (let [ l_file (volatile! p_file) l_filePath (volatile! nil) l_end (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_filePath (JR/invoke @l_file :jm_getPath_0))
            (vreset! l_end (JR/invoke @l_filePath :jm_indexOf_1 (WeblisketFinder/jstatic_KEY)))
            (if (< @l_end 0)
                (do
                (JR/jreturn nil)))
            (JR/jreturn (JR/invoke @l_filePath :jm_substring_2 0 @l_end)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstallationPath" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'WeblisketFinder :jm_getInstallationPath_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_getInstallationPath_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args) l_stringUtil (volatile! nil) l_vector (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_vector (JR/invoke (WeblisketFinder/jm_getInstance_0) :jm_findAll_1 (JR/fget @l_stringUtil :EMPTY_STRING)))
        (JR/println* (JR/invoke @l_vector :jm_size_0))))



