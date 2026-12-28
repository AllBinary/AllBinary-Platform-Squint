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
;; package org.allbinary.input.automation.module.osgi

(ns InputAutomationNewBundleRunnable (:require-macros [JR]))

(JR/register 'InputAutomationNewBundleRunnable nil '[RunnableInterface])

(def jsv_FILE (atom nil))
(def jsv_JAR_DIR_PROP (atom nil))
(def jsv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH (atom nil))
(def jsv_MODULES_START_LEVEL (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_FILE [] (JR/ensure-init jclinit-state jclinit) @jsv_FILE)
(defn jstatic_set_FILE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FILE v))
(defn jstatic_JAR_DIR_PROP [] (JR/ensure-init jclinit-state jclinit) @jsv_JAR_DIR_PROP)
(defn jstatic_set_JAR_DIR_PROP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_JAR_DIR_PROP v))
(defn jstatic_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH)
(defn jstatic_set_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH v))
(defn jstatic_MODULES_START_LEVEL [] (JR/ensure-init jclinit-state jclinit) @jsv_MODULES_START_LEVEL)
(defn jstatic_set_MODULES_START_LEVEL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MODULES_START_LEVEL v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_FILE "file:")
    (reset! jsv_JAR_DIR_PROP "org.knopflerfish.gosg.jars")
    (reset! jsv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH "ia/auto")
    (reset! jsv_MODULES_START_LEVEL 8)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :inputAutomationBundleActivator nil)
  (JR/fdefault this :running false)
  (JR/fdefault this :fileBasicArrayList nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_inputAutomationBundleActivator]
  (let [ l_inputAutomationBundleActivator p_inputAutomationBundleActivator]
    nil (jinitfields this)
        (JR/fset this :inputAutomationBundleActivator l_inputAutomationBundleActivator)
        (JR/fset this :fileBasicArrayList (BasicArrayListD/jnew_0)))
  this)

(defn jnew_1 [p_inputAutomationBundleActivator ]
  (let [o (JR/alloc 'InputAutomationNewBundleRunnable)] (jinit_1 o p_inputAutomationBundleActivator) o))

    
(defn jm_setThread_1 [this p_thread]
  (let [ l_thread p_thread]
        nil))
(JR/signature 'InputAutomationNewBundleRunnable :jm_setThread_1 "Ljava/lang/Thread;" 'jm_setThread_1)

    
(defn jm_isRunning_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/fget this :running))))))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running p_running]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :running l_running))))
(JR/signature 'InputAutomationNewBundleRunnable :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_updateModules_0 [this]
  (let [ l_list (volatile! nil) l_size (volatile! nil) l_bundle (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "updateModules")
        (vreset! l_list (InputAutomationNewBundleRunnable/jm_findNewModules_0 this))
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (vreset! l_bundle nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_bundle (InputAutomationNewBundleRunnable/jm_install_1 this (JR/invoke @l_list :jm_get_1 @l_index)))
            (if (some? @l_bundle)
                (do
                (JR/invoke @l_bundle :jm_start_1 (InputAutomationNewBundleRunnable/jstatic_MODULES_START_LEVEL))))))))

    
(defn jm_getAllJarSymbolicNameHashMap_0 [this]
  (let [ l_hashMap (volatile! nil) l_jarFileBasicArrayList (volatile! nil) l_size (volatile! nil) l_file (volatile! nil) l_fileInputStream (volatile! nil) l_jarInputStream (volatile! nil) l_manifest (volatile! nil) l_symbolicName (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getAllJarSymbolicNameHashMap")
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_jarFileBasicArrayList (InputAutomationNewBundleRunnable/jm_getJarModuleFileBasicArrayList_0 this))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Jar Module Files: ") (JR/s @l_jarFileBasicArrayList)) this "getAllJarSymbolicNameHashMap")
        (vreset! l_size (JR/invoke @l_jarFileBasicArrayList :jm_size_0))
        (vreset! l_file nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_file (JR/invoke @l_jarFileBasicArrayList :jm_get_1 @l_index))
            (if (not (JR/invoke @l_file :jm_isDirectory_0))
                (do
                (vreset! l_fileInputStream (JR/jvm-new java.io.FileInputStream @l_file))
                (vreset! l_jarInputStream (JR/jvm-new java.util.jar.JarInputStream @l_fileInputStream))
                (vreset! l_manifest (JR/invoke @l_jarInputStream :jm_getManifest_0))
                (if (nil? @l_manifest)
                    (do
                    nil)
                    (do
                    (vreset! l_symbolicName (JR/invoke (JR/invoke @l_manifest :jm_getMainAttributes_0) :jm_getValue_1 (JR/sget 'Constants "BUNDLE_SYMBOLICNAME")))
                    (if (some? @l_symbolicName)
                        (do
                        (JR/invoke @l_hashMap :jm_put_2 @l_symbolicName (JR/jvm-new java.net.URL (str (JR/s (InputAutomationNewBundleRunnable/jstatic_FILE)) (JR/s (JR/invoke @l_file :jm_getAbsolutePath_0)))))))))))))
        @l_hashMap))

    
(defn jm_getJarModuleFileBasicArrayList_0 [this]
  (let [ l_baseJarPath (volatile! nil) l_jarFileFilter (volatile! nil) l_path (volatile! nil) l_file (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getJarModuleFileBasicArrayList")
        (vreset! l_baseJarPath (java.lang.System/getProperty (InputAutomationNewBundleRunnable/jstatic_JAR_DIR_PROP)))
        (if (JR/invoke @l_baseJarPath :jm_startsWith_1 (InputAutomationNewBundleRunnable/jstatic_FILE))
            (do
            (vreset! l_baseJarPath (JR/invoke @l_baseJarPath :jm_substring_1 (JR/invoke (InputAutomationNewBundleRunnable/jstatic_FILE) :jm_length_0)))))
        (vreset! l_jarFileFilter (JR/scall 'BasicFileFilterUtil :jm_getInstance_1 ".jar"))
        (vreset! l_path (str (JR/s @l_baseJarPath) (JR/s (InputAutomationNewBundleRunnable/jstatic_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Path: ") (JR/s @l_path)) this "getJarModuleFileBasicArrayList")
        (vreset! l_file (JR/jvm-new java.io.File @l_path))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "File: ") (JR/s (JR/invoke @l_file :jm_getAbsolutePath_0)))) (JR/s " isDirectory: "))) (JR/s (JR/invoke @l_file :jm_isDirectory_0))) this "getJarModuleFileBasicArrayList")
        (JR/invoke (JR/scall 'SubDirectory :jm_getInstance_0) :jm_search_2 @l_jarFileFilter (JR/scall 'FileWrapperUtil :jm_wrapFile_1 @l_file))))

    
(defn jm_getInstalledJarSymbolicNameBasicArrayList_0 [this]
  (let [ l_vector (volatile! nil) l_bundleContext (volatile! nil) l_bundleArray (volatile! nil) l_bundle (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getInstalledJarSymbolicNameBasicArrayList")
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (vreset! l_bundleContext (JR/scall 'InputAutomationBundleActivator :jm_getBundleContext_0))
        (vreset! l_bundleArray (JR/invoke @l_bundleContext :jm_getBundles_0))
        (if (some? @l_bundleArray)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "bundleArray: ") (JR/s (JR/alen @l_bundleArray))) this "getInputAutomationModuleServices")
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_bundleArray)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_bundle (JR/aget* @l_bundleArray @l_index))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_bundle :jm_getSymbolicName_0))))))
        @l_vector))

    
(defn jm_isInstalled_1 [this p_symbolicName]
  (let [ l_symbolicName p_symbolicName l_list (volatile! nil) l_size (volatile! nil) l_nextSymbolicName (volatile! nil) l_index (volatile! nil)](JR/method
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) (JR/s l_symbolicName)) this "isInstalled")
        (vreset! l_list (InputAutomationNewBundleRunnable/jm_getInstalledJarSymbolicNameBasicArrayList_0 this))
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (vreset! l_nextSymbolicName nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextSymbolicName (JR/invoke @l_list :jm_get_1 @l_index))
            (if (== (JR/invoke @l_nextSymbolicName :jm_compareTo_1 l_symbolicName) 0)
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'InputAutomationNewBundleRunnable :jm_isInstalled_1 "Ljava/lang/String;" 'jm_isInstalled_1)

    
(defn jm_findNewModules_0 [this]
  (let [ l_vector (volatile! nil) l_hashMap (volatile! nil) l_set (volatile! nil) l_symbolicNameArray (volatile! nil) l_size (volatile! nil) l_symbolicName (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "findNewModules")
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (vreset! l_hashMap (InputAutomationNewBundleRunnable/jm_getAllJarSymbolicNameHashMap_0 this))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "All: ") (JR/s @l_hashMap)) this "findNewModules")
        (vreset! l_set (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_symbolicNameArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_symbolicNameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_symbolicName (JR/aget* @l_symbolicNameArray @l_index))
            (if (not (InputAutomationNewBundleRunnable/jm_isInstalled_1 this @l_symbolicName))
                (do
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_hashMap :jm_get_1 @l_symbolicName))))))
        @l_vector))

    
(defn jm_install_1 [this p_url]
  (let [ l_url p_url l_bundleContext (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) (JR/s l_url)) this "install")
        (vreset! l_bundleContext (JR/scall 'InputAutomationBundleActivator :jm_getBundleContext_0))
        (JR/invoke @l_bundleContext :jm_installBundle_1 (JR/to-string-of l_url))))
(JR/signature 'InputAutomationNewBundleRunnable :jm_install_1 "Ljava/net/URL;" 'jm_install_1)

    
(defn jm_run_0 [this]
  (let [ l_timeHelper (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :RUN))
            (JR/invoke this :jm_setRunning_1 true)
            (vreset! l_timeHelper (TimeDelayHelper/jnew_1 1000))
            (JR/jwhile true false (JR/invoke this :jm_isRunning_0)
                (JR/invoke @l_timeHelper :jm_setStartTimeTNT_0)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :ELAPSED)) (JR/s (JR/invoke @l_timeHelper :jm_getElapsedTNT_0))) this (JR/fget (JR/fget this :commonStrings) :RUN))
                (InputAutomationNewBundleRunnable/jm_updateModules_0 this)
                (JR/jbreak))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this (JR/fget (JR/fget this :commonStrings) :RUN)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :RUN) @l_e)) :else (throw jt)))))))



