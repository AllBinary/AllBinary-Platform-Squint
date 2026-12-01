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
;; package org.allbinary.logic.io.file

(ns FileListFetcher (:require-macros [JR]))

(JR/register 'FileListFetcher nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FileListFetcher/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :subDirectory nil)
    (JR/fset this :subDirectory (JR/scall 'SubDirectory :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'FileListFetcher)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FileListFetcher/jstatic_instance)))

    
(defn jm_getFiles_1 [this p_path]
  (let [ l_path (volatile! p_path) l_files (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_files (JR/invoke (JR/fget this :subDirectory) :jm_search_1 (JR/scall 'AbFile :jm_createAbFile_1 @l_path)))
            (JR/jreturn @l_files))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_e :jm_printStackTrace_0)
            (JR/println* (str (JR/s (str (JR/s (str (JR/s "Error: ") (JR/s @l_e))) (JR/s "\nMsg: "))) (JR/s (JR/invoke @l_e :jm_getMessage_0))))) :else (throw jt)))))
        nil)))
(JR/signature 'FileListFetcher :jm_getFiles_1 "Ljava/lang/String;" 'jm_getFiles_1)

    
(defn jm_getFiles_2_oLjava_lang_String_ALjava_lang_String_ [this p_path p_includeExtensions]
  (let [ l_path (volatile! p_path) l_includeExtensions (volatile! p_includeExtensions) l_includeExtensionBasicArrayList (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_visitorFileFilter (volatile! nil) l_files (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_includeExtensionBasicArrayList (BasicArrayListD/jnew_0))
            (vreset! l_size (JR/alen @l_includeExtensions))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_includeExtensionBasicArrayList :jm_add_1 (JR/aget* @l_includeExtensions @l_index))))
            (vreset! l_visitorFileFilter (VisitorFileFilter/jnew_1 (DirectoryOrIncludeFileExtensionBooleanFileVisitor/jnew_1 @l_includeExtensionBasicArrayList)))
            (vreset! l_files (JR/invoke (JR/fget this :subDirectory) :jm_search_2 @l_visitorFileFilter (JR/scall 'AbFile :jm_createAbFile_1 @l_path)))
            (JR/jreturn @l_files))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_e :jm_printStackTrace_0)
            (JR/println* (str (JR/s (str (JR/s (str (JR/s "Error: ") (JR/s @l_e))) (JR/s "\nMsg: "))) (JR/s (JR/invoke @l_e :jm_getMessage_0))))) :else (throw jt)))))
        nil)))
(JR/signature 'FileListFetcher :jm_getFiles_2 "Ljava/lang/String;[Ljava/lang/String;" 'jm_getFiles_2_oLjava_lang_String_ALjava_lang_String_)

(declare jm_getFiles_2_oLjava_lang_String_ALjava_lang_String_ jm_getFiles_2_oLjava_lang_String_Ljava_lang_String_)
(defn jm_getFiles_2 [& jargs]
  (JR/overload "jm_getFiles_2" [["Ljava/lang/String;[Ljava/lang/String;" jm_getFiles_2_oLjava_lang_String_ALjava_lang_String_]["Ljava/lang/String;Ljava/lang/String;" jm_getFiles_2_oLjava_lang_String_Ljava_lang_String_]] (rest jargs) jargs))

    
(defn jm_getFiles_2_oLjava_lang_String_Ljava_lang_String_ [this p_path p_includeExtension]
  (let [ l_path (volatile! p_path) l_includeExtension (volatile! p_includeExtension) l_includeExtensionBasicArrayList (volatile! nil) l_visitorFileFilter (volatile! nil) l_files (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_includeExtensionBasicArrayList (BasicArrayListD/jnew_0))
            (JR/invoke @l_includeExtensionBasicArrayList :jm_add_1 @l_includeExtension)
            (vreset! l_visitorFileFilter (VisitorFileFilter/jnew_1 (DirectoryOrIncludeFileExtensionBooleanFileVisitor/jnew_1 @l_includeExtensionBasicArrayList)))
            (vreset! l_files (JR/invoke (JR/fget this :subDirectory) :jm_search_2 @l_visitorFileFilter (JR/scall 'AbFile :jm_createAbFile_1 @l_path)))
            (JR/jreturn @l_files))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_e :jm_printStackTrace_0)
            (JR/println* (str (JR/s (str (JR/s (str (JR/s "Error: ") (JR/s @l_e))) (JR/s "\nMsg: "))) (JR/s (JR/invoke @l_e :jm_getMessage_0))))) :else (throw jt)))))
        nil)))
(JR/signature 'FileListFetcher :jm_getFiles_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_getFiles_2_oLjava_lang_String_Ljava_lang_String_)

    
(defn jm_getFiles_3 [this p_path p_pathIncludes p_includeExtension]
  (let [ l_path (volatile! p_path) l_pathIncludes (volatile! p_pathIncludes) l_includeExtension (volatile! p_includeExtension) l_includeExtensionBasicArrayList (volatile! nil) l_visitorFileFilter (volatile! nil) l_files (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_includeExtensionBasicArrayList (BasicArrayListD/jnew_0))
            (JR/invoke @l_includeExtensionBasicArrayList :jm_add_1 @l_includeExtension)
            (vreset! l_visitorFileFilter (VisitorFileFilter/jnew_1 (DirectoryOrIncludeFileExtensionBooleanFileVisitor/jnew_2 @l_includeExtensionBasicArrayList @l_pathIncludes)))
            (vreset! l_files (JR/invoke (JR/fget this :subDirectory) :jm_search_2 @l_visitorFileFilter (JR/scall 'AbFile :jm_createAbFile_1 @l_path)))
            (JR/jreturn @l_files))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_e :jm_printStackTrace_0)
            (JR/println* (str (JR/s (str (JR/s (str (JR/s "Error: ") (JR/s @l_e))) (JR/s "\nMsg: "))) (JR/s (JR/invoke @l_e :jm_getMessage_0))))) :else (throw jt)))))
        nil)))
(JR/signature 'FileListFetcher :jm_getFiles_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_getFiles_3)

    
(defn jm_getTrackedFiles_2_oLjava_lang_String_ALjava_lang_String_ [this p_path p_includeExtensions]
  (let [ l_path (volatile! p_path) l_includeExtensions (volatile! p_includeExtensions) l_includeExtensionBasicArrayList (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_visitorFileFilter (volatile! nil) l_files (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_includeExtensionBasicArrayList (BasicArrayListD/jnew_0))
            (vreset! l_size (JR/alen @l_includeExtensions))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_includeExtensionBasicArrayList :jm_add_1 (JR/aget* @l_includeExtensions @l_index))))
            (vreset! l_visitorFileFilter (VisitorFileFilter/jnew_1 (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor/jnew_1 @l_includeExtensionBasicArrayList)))
            (vreset! l_files (JR/invoke (JR/fget this :subDirectory) :jm_search_2 @l_visitorFileFilter (JR/scall 'AbFile :jm_createAbFile_1 @l_path)))
            (JR/jreturn @l_files))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_e :jm_printStackTrace_0)
            (JR/println* (str (JR/s (str (JR/s (str (JR/s "Error: ") (JR/s @l_e))) (JR/s "\nMsg: "))) (JR/s (JR/invoke @l_e :jm_getMessage_0))))) :else (throw jt)))))
        nil)))
(JR/signature 'FileListFetcher :jm_getTrackedFiles_2 "Ljava/lang/String;[Ljava/lang/String;" 'jm_getTrackedFiles_2_oLjava_lang_String_ALjava_lang_String_)

(declare jm_getTrackedFiles_2_oLjava_lang_String_ALjava_lang_String_ jm_getTrackedFiles_2_oLjava_lang_String_Ljava_lang_String_)
(defn jm_getTrackedFiles_2 [& jargs]
  (JR/overload "jm_getTrackedFiles_2" [["Ljava/lang/String;[Ljava/lang/String;" jm_getTrackedFiles_2_oLjava_lang_String_ALjava_lang_String_]["Ljava/lang/String;Ljava/lang/String;" jm_getTrackedFiles_2_oLjava_lang_String_Ljava_lang_String_]] (rest jargs) jargs))

    
(defn jm_getTrackedFiles_2_oLjava_lang_String_Ljava_lang_String_ [this p_path p_includeExtension]
  (let [ l_path (volatile! p_path) l_includeExtension (volatile! p_includeExtension) l_includeExtensionBasicArrayList (volatile! nil) l_visitorFileFilter (volatile! nil) l_files (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_includeExtensionBasicArrayList (BasicArrayListD/jnew_0))
            (JR/invoke @l_includeExtensionBasicArrayList :jm_add_1 @l_includeExtension)
            (vreset! l_visitorFileFilter (VisitorFileFilter/jnew_1 (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor/jnew_1 @l_includeExtensionBasicArrayList)))
            (vreset! l_files (JR/invoke (JR/fget this :subDirectory) :jm_search_2 @l_visitorFileFilter (JR/scall 'AbFile :jm_createAbFile_1 @l_path)))
            (JR/jreturn @l_files))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_e :jm_printStackTrace_0)
            (JR/println* (str (JR/s (str (JR/s (str (JR/s "Error: ") (JR/s @l_e))) (JR/s "\nMsg: "))) (JR/s (JR/invoke @l_e :jm_getMessage_0))))) :else (throw jt)))))
        nil)))
(JR/signature 'FileListFetcher :jm_getTrackedFiles_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_getTrackedFiles_2_oLjava_lang_String_Ljava_lang_String_)

    
(defn jm_getDirectories_1 [this p_path]
  (let [ l_path (volatile! p_path) l_visitorFileFilter (volatile! nil) l_files (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_visitorFileFilter (VisitorFileFilter/jnew_1 (DirectoryBooleanFileVisitor/jnew_0)))
            (vreset! l_files (JR/invoke (JR/fget this :subDirectory) :jm_search_2 @l_visitorFileFilter (JR/scall 'AbFile :jm_createAbFile_1 @l_path)))
            (JR/jreturn @l_files))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_e :jm_printStackTrace_0)
            (JR/println* (str (JR/s (str (JR/s (str (JR/s "Error: ") (JR/s @l_e))) (JR/s "\nMsg: "))) (JR/s (JR/invoke @l_e :jm_getMessage_0))))) :else (throw jt)))))
        nil)))
(JR/signature 'FileListFetcher :jm_getDirectories_1 "Ljava/lang/String;" 'jm_getDirectories_1)



