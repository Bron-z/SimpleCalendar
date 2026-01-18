import markdown
from pathlib import Path

def convert_markdown_to_html(md_file, html_file):
    """Convert Markdown file to HTML"""
    try:
        # Read the markdown file
        with open(md_file, 'r', encoding='utf-8') as f:
            md_content = f.read()
        
        # Convert markdown to HTML
        html_content = markdown.markdown(md_content, extensions=['tables', 'fenced_code'])
        
        # Create full HTML document with styling
        full_html = f"""
        <!DOCTYPE html>
        <html>
        <head>
            <meta charset="utf-8">
            <title>Fynance App Development Summary</title>
            <style>
                body {{
                    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                    line-height: 1.6;
                    margin: 40px;
                    color: #333;
                    max-width: 1200px;
                    margin-left: auto;
                    margin-right: auto;
                }}
                h1 {{
                    color: #9B7EDE;
                    border-bottom: 3px solid #9B7EDE;
                    padding-bottom: 10px;
                    text-align: center;
                }}
                h2 {{
                    color: #6B46C1;
                    margin-top: 30px;
                    border-left: 4px solid #9B7EDE;
                    padding-left: 15px;
                }}
                h3 {{
                    color: #553C9A;
                    margin-top: 25px;
                }}
                .checkmark {{
                    color: #10B981;
                    font-weight: bold;
                }}
                .phase {{
                    background-color: #F3F4F6;
                    padding: 15px;
                    border-radius: 8px;
                    margin: 15px 0;
                    border-left: 4px solid #9B7EDE;
                }}
                .tech-stack {{
                    background-color: #E0E7FF;
                    padding: 10px;
                    border-radius: 6px;
                    margin: 10px 0;
                }}
                .conclusion {{
                    background-color: #FEF3C7;
                    padding: 20px;
                    border-radius: 10px;
                    margin: 20px 0;
                    border: 2px solid #F59E0B;
                }}
                table {{
                    border-collapse: collapse;
                    width: 100%;
                    margin: 15px 0;
                }}
                th, td {{
                    border: 1px solid #D1D5DB;
                    padding: 8px 12px;
                    text-align: left;
                }}
                th {{
                    background-color: #9B7EDE;
                    color: white;
                }}
                code {{
                    background-color: #F3F4F6;
                    padding: 2px 6px;
                    border-radius: 4px;
                    font-family: 'Courier New', monospace;
                }}
                pre {{
                    background-color: #1F2937;
                    color: #F9FAFB;
                    padding: 15px;
                    border-radius: 6px;
                    overflow-x: auto;
                }}
                .header-info {{
                    text-align: center;
                    background-color: #F8FAFC;
                    padding: 20px;
                    border-radius: 10px;
                    margin-bottom: 30px;
                    border: 2px solid #E2E8F0;
                }}
                .feature-list {{
                    background-color: #F0F9FF;
                    padding: 15px;
                    border-radius: 8px;
                    margin: 15px 0;
                }}
                .pdf-instructions {{
                    background-color: #FEF3C7;
                    padding: 15px;
                    border-radius: 8px;
                    margin: 20px 0;
                    border: 2px solid #F59E0B;
                    text-align: center;
                }}
            </style>
        </head>
        <body>
            <div class="header-info">
                <h1>📱 Fynance App Development Summary</h1>
                <p><strong>Project Status:</strong> Complete and Ready for Distribution</p>
                <p><strong>Technology Stack:</strong> Kotlin + Jetpack Compose + Material Design 3</p>
                <p><strong>Development Team:</strong> AI Assistant + User Collaboration</p>
            </div>
            
            {html_content}
            
            <div class="pdf-instructions">
                <h3>💡 How to Save as PDF:</h3>
                <p><strong>Method 1:</strong> Press Ctrl+P (or Cmd+P on Mac) and select "Save as PDF"</p>
                <p><strong>Method 2:</strong> Right-click → Print → Save as PDF</p>
                <p><strong>Method 3:</strong> Use browser's "Save Page As" → PDF option</p>
            </div>
        </body>
        </html>
        """
        
        # Write HTML file
        with open(html_file, 'w', encoding='utf-8') as f:
            f.write(full_html)
        
        print(f"✅ Successfully converted {md_file} to {html_file}")
        print(f"📄 Open {html_file} in your browser to view the formatted document")
        print(f"💾 Use Ctrl+P to save as PDF")
        
    except Exception as e:
        print(f"❌ Error converting file: {e}")

if __name__ == "__main__":
    md_file = "Fynance_App_Development_Summary.md"
    html_file = "Fynance_App_Development_Summary.html"
    
    if Path(md_file).exists():
        convert_markdown_to_html(md_file, html_file)
    else:
        print(f"❌ Markdown file {md_file} not found!")



