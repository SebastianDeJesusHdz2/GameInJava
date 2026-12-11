using System;
using System.Diagnostics;
using System.IO;
using System.IO.Compression;
using System.Reflection;
using System.Windows.Forms;

internal static class WindowsLauncher
{
    [STAThread]
    private static int Main()
    {
        string directory = Path.Combine(Path.GetTempPath(), "HikariRebellion-" + Guid.NewGuid().ToString("N"));
        try
        {
            Directory.CreateDirectory(directory);
            using (Stream archive = Assembly.GetExecutingAssembly().GetManifestResourceStream("GameArchive"))
            using (ZipArchive bundle = new ZipArchive(archive, ZipArchiveMode.Read))
            {
                bundle.ExtractToDirectory(directory);
            }

            string game = Path.Combine(directory, "HikariRebellion.jar");
            var start = new ProcessStartInfo
            {
                FileName = Path.Combine(directory, "runtime", "bin", "javaw.exe"),
                Arguments = "-jar \"" + game + "\"",
                WorkingDirectory = directory,
                UseShellExecute = false,
                CreateNoWindow = true
            };
            using (Process process = Process.Start(start))
            {
                process.WaitForExit();
                if (process.ExitCode != 0)
                {
                    MessageBox.Show("El juego terminó con el código " + process.ExitCode + ".",
                        "Hikari Rebellion", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }
                return process.ExitCode;
            }
        }
        catch (Exception error)
        {
            MessageBox.Show("No se pudo iniciar el juego.\n\n" + error.Message,
                "Hikari Rebellion", MessageBoxButtons.OK, MessageBoxIcon.Error);
            return 1;
        }
        finally
        {
            try
            {
                if (Directory.Exists(directory)) Directory.Delete(directory, true);
            }
            catch (IOException) { }
            catch (UnauthorizedAccessException) { }
        }
    }
}
